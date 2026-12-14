package app.fxaccent.patches.firefox.accent

import app.morphe.patcher.patch.PatchException
import com.android.tools.smali.dexlib2.Opcodes
import com.android.tools.smali.dexlib2.writer.builder.DexBuilder
import com.android.tools.smali.dexlib2.writer.io.MemoryDataStore
import com.android.tools.smali.smali.LexerErrorInterface
import com.android.tools.smali.smali.smaliFlexLexer
import com.android.tools.smali.smali.smaliParser
import com.android.tools.smali.smali.smaliTreeWalker
import org.antlr.runtime.CommonTokenStream
import org.antlr.runtime.TokenSource
import org.antlr.runtime.tree.CommonTreeNodeStream
import java.io.StringReader

/**
 * The code this patch adds to Firefox, as a class merged into the app (a Morphe extension).
 * It is written in smali and compiled to DEX when the patch runs, so the patches need no Android SDK.
 *
 * `app.fxaccent.FxColors`:
 * - `enabled()`: whether system colors are on: Android 12+ and the setting in Settings > Customize
 *   (default on). Read once per process: a change applies after Firefox restarts.
 * - `install(Application)`: called first in `FenixApplication.onCreate()`. If system colors are on, loads
 *   [SystemColorTable] (the colors resources of Firefox as references to system colors) as a
 *   [android.content.res.loader.ResourcesLoader] and adds it to the resources of the application and of
 *   every activity, before the activity is created. The colors of the APK are the static ones, so with
 *   the setting off, or if anything fails here, Firefox shows those. Also restarts Firefox when the
 *   setting changes, as the colors of the Compose UI are read once, when Firefox starts.
 *
 * `app.fxaccent.RestartActivity`, in its own process: stops the processes of Firefox and starts it again,
 * the way ProcessPhoenix does. Started by the setting and by the "Apply system colors" button.
 */
internal object RuntimeExtension {
    const val CLASS = "Lapp/fxaccent/FxColors;"
    const val ENABLED = "$CLASS->enabled()Z"
    const val INSTALL = "$CLASS->install(Landroid/app/Application;)V"

    /** Key of the setting, in the default shared preferences that the preference screens persist to. */
    const val PREFERENCE_KEY = "pref_key_fxaccent_system_colors"

    /** Path of the table in the APK. */
    const val TABLE_ASSET = "fxaccent/system-colors.arsc"

    const val RESTART_ACTIVITY = "app.fxaccent.RestartActivity"

    private val RESTART_SOURCE = """
        .class public final Lapp/fxaccent/RestartActivity;
        .super Landroid/app/Activity;

        .method public constructor <init>()V
            .registers 1
            invoke-direct { p0 }, Landroid/app/Activity;-><init>()V
            return-void
        .end method

        .method protected onCreate(Landroid/os/Bundle;)V
            .registers 7
            invoke-super { p0, p1 }, Landroid/app/Activity;->onCreate(Landroid/os/Bundle;)V
            :try_start
            invoke-virtual { p0 }, Landroid/content/Context;->getPackageName()Ljava/lang/String;
            move-result-object v0
            # Stop every other process of Firefox: the main one and the Gecko ones.
            invoke-static { }, Landroid/os/Process;->myPid()I
            move-result v4
            const-string v1, "activity"
            invoke-virtual { p0, v1 }, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;
            move-result-object v1
            check-cast v1, Landroid/app/ActivityManager;
            invoke-virtual { v1 }, Landroid/app/ActivityManager;->getRunningAppProcesses()Ljava/util/List;
            move-result-object v1
            if-eqz v1, :start
            invoke-interface { v1 }, Ljava/util/List;->iterator()Ljava/util/Iterator;
            move-result-object v1
            :next
            invoke-interface { v1 }, Ljava/util/Iterator;->hasNext()Z
            move-result v2
            if-eqz v2, :start
            invoke-interface { v1 }, Ljava/util/Iterator;->next()Ljava/lang/Object;
            move-result-object v2
            check-cast v2, Landroid/app/ActivityManager${'$'}RunningAppProcessInfo;
            iget v3, v2, Landroid/app/ActivityManager${'$'}RunningAppProcessInfo;->pid:I
            if-eq v3, v4, :next
            invoke-static { v3 }, Landroid/os/Process;->killProcess(I)V
            goto :next
            :start
            invoke-virtual { p0 }, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;
            move-result-object v1
            invoke-virtual { v1, v0 }, Landroid/content/pm/PackageManager;->getLaunchIntentForPackage(Ljava/lang/String;)Landroid/content/Intent;
            move-result-object v1
            if-eqz v1, :end
            # FLAG_ACTIVITY_NEW_TASK | FLAG_ACTIVITY_CLEAR_TASK
            const v2, 0x10008000
            invoke-virtual { v1, v2 }, Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;
            invoke-virtual { p0, v1 }, Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V
            :try_end
            .catchall { :try_start .. :try_end } :failed
            :end
            invoke-virtual { p0 }, Landroid/app/Activity;->finish()V
            invoke-static { }, Ljava/lang/Runtime;->getRuntime()Ljava/lang/Runtime;
            move-result-object v0
            const/4 v1, 0x0
            invoke-virtual { v0, v1 }, Ljava/lang/Runtime;->exit(I)V
            return-void
            :failed
            move-exception v0
            const-string v1, "FxAccent"
            const-string v2, "Cannot restart Firefox"
            invoke-static { v1, v2, v0 }, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
            goto :end
        .end method
    """.trimIndent()

    private val SOURCE = """
        .class public final Lapp/fxaccent/FxColors;
        .super Ljava/lang/Object;
        .implements Landroid/app/Application${'$'}ActivityLifecycleCallbacks;
        .implements Landroid/content/SharedPreferences${'$'}OnSharedPreferenceChangeListener;

        # 0: not read yet, 1: on, 2: off.
        .field private static state:I

        .field private static loader:Landroid/content/res/loader/ResourcesLoader;

        .field private static application:Landroid/content/Context;

        # SharedPreferences keeps its listeners in a weak map.
        .field private static listener:Lapp/fxaccent/FxColors;

        .method public constructor <init>()V
            .registers 1
            invoke-direct { p0 }, Ljava/lang/Object;-><init>()V
            return-void
        .end method

        .method public static enabled()Z
            .registers 2
            sget v0, Lapp/fxaccent/FxColors;->state:I
            if-nez v0, :known
            invoke-static { }, Lapp/fxaccent/FxColors;->application()Landroid/content/Context;
            move-result-object v1
            if-nez v1, :read
            # No application yet: nothing to read the setting from, and nothing reads colors this early.
            const/4 v0, 0x1
            return v0
            :read
            invoke-static { v1 }, Lapp/fxaccent/FxColors;->read(Landroid/content/Context;)I
            move-result v0
            sput v0, Lapp/fxaccent/FxColors;->state:I
            :known
            const/4 v1, 0x1
            if-ne v0, v1, :off
            return v1
            :off
            const/4 v0, 0x0
            return v0
        .end method

        # The default shared preferences, which the preference screens persist to.
        .method private static preferences(Landroid/content/Context;)Landroid/content/SharedPreferences;
            .registers 3
            new-instance v0, Ljava/lang/StringBuilder;
            invoke-direct { v0 }, Ljava/lang/StringBuilder;-><init>()V
            invoke-virtual { p0 }, Landroid/content/Context;->getPackageName()Ljava/lang/String;
            move-result-object v1
            invoke-virtual { v0, v1 }, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;
            const-string v1, "_preferences"
            invoke-virtual { v0, v1 }, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;
            invoke-virtual { v0 }, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;
            move-result-object v0
            const/4 v1, 0x0
            invoke-virtual { p0, v0, v1 }, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;
            move-result-object v0
            return-object v0
        .end method

        .method private static read(Landroid/content/Context;)I
            .registers 4
            sget v0, Landroid/os/Build${'$'}VERSION;->SDK_INT:I
            const/16 v1, 0x1f
            if-lt v0, v1, :off
            :try_start
            invoke-static { p0 }, Lapp/fxaccent/FxColors;->preferences(Landroid/content/Context;)Landroid/content/SharedPreferences;
            move-result-object v0
            const-string v1, "$PREFERENCE_KEY"
            const/4 v2, 0x1
            invoke-interface { v0, v1, v2 }, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z
            move-result v0
            :try_end
            .catchall { :try_start .. :try_end } :failed
            if-eqz v0, :off
            const/4 v0, 0x1
            return v0
            :off
            const/4 v0, 0x2
            return v0
            :failed
            move-exception v0
            const/4 v0, 0x1
            return v0
        .end method

        .method private static application()Landroid/content/Context;
            .registers 4
            :try_start
            const-string v0, "android.app.ActivityThread"
            invoke-static { v0 }, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;
            move-result-object v0
            const-string v1, "currentApplication"
            const/4 v2, 0x0
            new-array v3, v2, [Ljava/lang/Class;
            invoke-virtual { v0, v1, v3 }, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;
            move-result-object v0
            const/4 v1, 0x0
            new-array v3, v2, [Ljava/lang/Object;
            invoke-virtual { v0, v1, v3 }, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
            move-result-object v0
            check-cast v0, Landroid/content/Context;
            return-object v0
            :try_end
            .catchall { :try_start .. :try_end } :failed
            :failed
            move-exception v0
            const/4 v0, 0x0
            return-object v0
        .end method

        .method public static install(Landroid/app/Application;)V
            .registers 4
            :try_start
            invoke-static { p0 }, Lapp/fxaccent/FxColors;->read(Landroid/content/Context;)I
            move-result v0
            sput v0, Lapp/fxaccent/FxColors;->state:I
            sget v0, Landroid/os/Build${'$'}VERSION;->SDK_INT:I
            const/16 v1, 0x1f
            if-lt v0, v1, :done
            # Only the main process shows UI. The others (Gecko content, crash reporter, restart) would
            # only race to write the same file.
            invoke-static { }, Landroid/app/Application;->getProcessName()Ljava/lang/String;
            move-result-object v0
            invoke-virtual { p0 }, Landroid/content/Context;->getPackageName()Ljava/lang/String;
            move-result-object v1
            invoke-virtual { v1, v0 }, Ljava/lang/String;->equals(Ljava/lang/Object;)Z
            move-result v0
            if-eqz v0, :done
            sput-object p0, Lapp/fxaccent/FxColors;->application:Landroid/content/Context;
            new-instance v0, Lapp/fxaccent/FxColors;
            invoke-direct { v0 }, Lapp/fxaccent/FxColors;-><init>()V
            sput-object v0, Lapp/fxaccent/FxColors;->listener:Lapp/fxaccent/FxColors;
            invoke-static { p0 }, Lapp/fxaccent/FxColors;->preferences(Landroid/content/Context;)Landroid/content/SharedPreferences;
            move-result-object v1
            invoke-interface { v1, v0 }, Landroid/content/SharedPreferences;->registerOnSharedPreferenceChangeListener(Landroid/content/SharedPreferences${'$'}OnSharedPreferenceChangeListener;)V
            sget v0, Lapp/fxaccent/FxColors;->state:I
            const/4 v1, 0x1
            if-ne v0, v1, :done
            invoke-static { p0 }, Lapp/fxaccent/FxColors;->createLoader(Landroid/content/Context;)Landroid/content/res/loader/ResourcesLoader;
            move-result-object v0
            sput-object v0, Lapp/fxaccent/FxColors;->loader:Landroid/content/res/loader/ResourcesLoader;
            invoke-virtual { p0 }, Landroid/content/Context;->getResources()Landroid/content/res/Resources;
            move-result-object v0
            invoke-static { v0 }, Lapp/fxaccent/FxColors;->attach(Landroid/content/res/Resources;)V
            sget-object v0, Lapp/fxaccent/FxColors;->listener:Lapp/fxaccent/FxColors;
            invoke-virtual { p0, v0 }, Landroid/app/Application;->registerActivityLifecycleCallbacks(Landroid/app/Application${'$'}ActivityLifecycleCallbacks;)V
            :try_end
            .catchall { :try_start .. :try_end } :failed
            :done
            return-void
            :failed
            move-exception v0
            # The views keep the static colors: make the Compose colors match them.
            const/4 v1, 0x2
            sput v1, Lapp/fxaccent/FxColors;->state:I
            const/4 v1, 0x0
            sput-object v1, Lapp/fxaccent/FxColors;->loader:Landroid/content/res/loader/ResourcesLoader;
            const-string v1, "FxAccent"
            const-string v2, "Cannot use system colors"
            invoke-static { v1, v2, v0 }, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
            return-void
        .end method

        .method private static createLoader(Landroid/content/Context;)Landroid/content/res/loader/ResourcesLoader;
            .registers 7
            # ResourcesProvider.loadFromTable needs a file, and assets are compressed: copy it out.
            new-instance v0, Ljava/io/File;
            invoke-virtual { p0 }, Landroid/content/Context;->getCodeCacheDir()Ljava/io/File;
            move-result-object v1
            const-string v2, "fxaccent-system-colors.arsc"
            invoke-direct { v0, v1, v2 }, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V
            invoke-virtual { p0 }, Landroid/content/Context;->getAssets()Landroid/content/res/AssetManager;
            move-result-object v1
            const-string v2, "$TABLE_ASSET"
            invoke-virtual { v1, v2 }, Landroid/content/res/AssetManager;->open(Ljava/lang/String;)Ljava/io/InputStream;
            move-result-object v1
            new-instance v2, Ljava/io/FileOutputStream;
            invoke-direct { v2, v0 }, Ljava/io/FileOutputStream;-><init>(Ljava/io/File;)V
            const/16 v3, 0x2000
            new-array v3, v3, [B
            :copy
            invoke-virtual { v1, v3 }, Ljava/io/InputStream;->read([B)I
            move-result v4
            if-lez v4, :copied
            const/4 v5, 0x0
            invoke-virtual { v2, v3, v5, v4 }, Ljava/io/OutputStream;->write([BII)V
            goto :copy
            :copied
            invoke-virtual { v2 }, Ljava/io/OutputStream;->close()V
            invoke-virtual { v1 }, Ljava/io/InputStream;->close()V
            # MODE_READ_ONLY
            const/high16 v1, 0x10000000
            invoke-static { v0, v1 }, Landroid/os/ParcelFileDescriptor;->open(Ljava/io/File;I)Landroid/os/ParcelFileDescriptor;
            move-result-object v0
            const/4 v1, 0x0
            invoke-static { v0, v1 }, Landroid/content/res/loader/ResourcesProvider;->loadFromTable(Landroid/os/ParcelFileDescriptor;Landroid/content/res/loader/AssetsProvider;)Landroid/content/res/loader/ResourcesProvider;
            move-result-object v1
            new-instance v0, Landroid/content/res/loader/ResourcesLoader;
            invoke-direct { v0 }, Landroid/content/res/loader/ResourcesLoader;-><init>()V
            invoke-virtual { v0, v1 }, Landroid/content/res/loader/ResourcesLoader;->addProvider(Landroid/content/res/loader/ResourcesProvider;)V
            return-object v0
        .end method

        .method private static attach(Landroid/content/res/Resources;)V
            .registers 4
            sget-object v0, Lapp/fxaccent/FxColors;->loader:Landroid/content/res/loader/ResourcesLoader;
            if-eqz v0, :done
            if-eqz p0, :done
            invoke-virtual { p0 }, Landroid/content/res/Resources;->getLoaders()Ljava/util/List;
            move-result-object v1
            invoke-interface { v1, v0 }, Ljava/util/List;->contains(Ljava/lang/Object;)Z
            move-result v1
            if-nez v1, :done
            const/4 v1, 0x1
            new-array v1, v1, [Landroid/content/res/loader/ResourcesLoader;
            const/4 v2, 0x0
            aput-object v0, v1, v2
            invoke-virtual { p0, v1 }, Landroid/content/res/Resources;->addLoaders([Landroid/content/res/loader/ResourcesLoader;)V
            :done
            return-void
        .end method

        .method public onActivityPreCreated(Landroid/app/Activity;Landroid/os/Bundle;)V
            .registers 5
            :try_start
            invoke-virtual { p1 }, Landroid/app/Activity;->getResources()Landroid/content/res/Resources;
            move-result-object v0
            invoke-static { v0 }, Lapp/fxaccent/FxColors;->attach(Landroid/content/res/Resources;)V
            :try_end
            .catchall { :try_start .. :try_end } :failed
            return-void
            :failed
            move-exception v0
            const-string v1, "FxAccent"
            invoke-static { v1, v1, v0 }, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
            return-void
        .end method

        # The setting changed: write it now, as the restart stops this process, and restart.
        .method public onSharedPreferenceChanged(Landroid/content/SharedPreferences;Ljava/lang/String;)V
            .registers 6
            :try_start
            const-string v0, "$PREFERENCE_KEY"
            invoke-virtual { v0, p2 }, Ljava/lang/String;->equals(Ljava/lang/Object;)Z
            move-result v0
            if-eqz v0, :done
            invoke-interface { p1 }, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences${'$'}Editor;
            move-result-object v0
            invoke-interface { v0 }, Landroid/content/SharedPreferences${'$'}Editor;->commit()Z
            sget-object v0, Lapp/fxaccent/FxColors;->application:Landroid/content/Context;
            if-eqz v0, :done
            new-instance v1, Landroid/content/Intent;
            invoke-direct { v1 }, Landroid/content/Intent;-><init>()V
            const-string v2, "$RESTART_ACTIVITY"
            invoke-virtual { v1, v0, v2 }, Landroid/content/Intent;->setClassName(Landroid/content/Context;Ljava/lang/String;)Landroid/content/Intent;
            # FLAG_ACTIVITY_NEW_TASK
            const/high16 v2, 0x10000000
            invoke-virtual { v1, v2 }, Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;
            invoke-virtual { v0, v1 }, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V
            :try_end
            .catchall { :try_start .. :try_end } :failed
            :done
            return-void
            :failed
            move-exception v0
            const-string v1, "FxAccent"
            invoke-static { v1, v1, v0 }, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
            return-void
        .end method

        .method public onActivityCreated(Landroid/app/Activity;Landroid/os/Bundle;)V
            .registers 3
            return-void
        .end method

        .method public onActivityStarted(Landroid/app/Activity;)V
            .registers 2
            return-void
        .end method

        .method public onActivityResumed(Landroid/app/Activity;)V
            .registers 2
            return-void
        .end method

        .method public onActivityPaused(Landroid/app/Activity;)V
            .registers 2
            return-void
        .end method

        .method public onActivityStopped(Landroid/app/Activity;)V
            .registers 2
            return-void
        .end method

        .method public onActivitySaveInstanceState(Landroid/app/Activity;Landroid/os/Bundle;)V
            .registers 3
            return-void
        .end method

        .method public onActivityDestroyed(Landroid/app/Activity;)V
            .registers 2
            return-void
        .end method
    """.trimIndent()

    /** The classes compiled to a DEX file. */
    fun dex(): ByteArray {
        val builder = DexBuilder(Opcodes.forApi(26))
        listOf(SOURCE, RESTART_SOURCE).forEach { source -> compile(source, builder) }

        val store = MemoryDataStore(16 * 1024)
        builder.writeTo(store)
        return store.buffer.copyOf(store.size)
    }

    private fun compile(source: String, builder: DexBuilder) {
        val name = source.lineSequence().first()
        val lexer = smaliFlexLexer(StringReader(source), 26)
        val tokens = CommonTokenStream(lexer as TokenSource)
        val parser = smaliParser(tokens).apply { setApiLevel(26) }
        val result = parser.smali_file()
        if (parser.numberOfSyntaxErrors > 0 || (lexer as LexerErrorInterface).numberOfSyntaxErrors > 0) {
            throw PatchException("Could not parse the smali of $name")
        }

        val errors = mutableListOf<String>()
        val walker = object : smaliTreeWalker(CommonTreeNodeStream(result.tree).apply { tokenStream = tokens }) {
            override fun emitErrorMessage(msg: String) {
                errors += msg
            }
        }
        walker.setApiLevel(26)
        walker.setDexBuilder(builder)
        walker.smali_file()
        if (errors.isNotEmpty()) throw PatchException("Could not compile $name:\n${errors.joinToString("\n")}")
    }
}
