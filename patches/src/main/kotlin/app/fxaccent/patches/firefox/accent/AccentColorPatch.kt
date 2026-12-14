package app.fxaccent.patches.firefox.accent

import app.fxaccent.patches.firefox.shared.Constants.COMPATIBILITY_FIREFOX
import app.morphe.patcher.extensions.InstructionExtensions.addInstructions
import app.morphe.patcher.extensions.InstructionExtensions.replaceInstruction
import app.morphe.patcher.patch.PatchException
import app.morphe.patcher.patch.booleanOption
import app.morphe.patcher.patch.classDefByOrNull
import app.morphe.patcher.patch.classDefForEach
import app.morphe.patcher.patch.listDecodableFiles
import app.morphe.patcher.patch.mutableClassDefBy
import app.morphe.patcher.patch.patch
import app.morphe.patcher.patch.resourceXml
import app.morphe.patcher.patch.stringOption
import app.morphe.patcher.util.proxy.mutableTypes.MutableClass
import app.morphe.patcher.util.proxy.mutableTypes.MutableMethod
import com.android.tools.smali.dexlib2.Opcode
import com.android.tools.smali.dexlib2.builder.instruction.BuilderInstruction31i
import com.android.tools.smali.dexlib2.builder.instruction.BuilderInstruction51l
import com.android.tools.smali.dexlib2.iface.ClassDef
import com.android.tools.smali.dexlib2.iface.Method
import com.android.tools.smali.dexlib2.iface.instruction.Instruction
import com.android.tools.smali.dexlib2.iface.instruction.NarrowLiteralInstruction
import com.android.tools.smali.dexlib2.iface.instruction.OneRegisterInstruction
import com.android.tools.smali.dexlib2.iface.instruction.ReferenceInstruction
import com.android.tools.smali.dexlib2.iface.instruction.WideLiteralInstruction
import com.android.tools.smali.dexlib2.iface.reference.FieldReference
import com.android.tools.smali.dexlib2.iface.reference.MethodReference
import java.util.logging.Logger

/**
 * Source files (the `.source` attribute is kept by R8) of the classes that declare the purple colors
 * of the Compose UI as literals. Their obfuscated class names change with every release.
 */
private val COLOR_SOURCE_FILES = setOf(
    NOVA_COLORS_SOURCE_FILE,
    "PhotonColors.kt",
    "AcornColors.kt",
    "AcornGradientScheme.kt",
    "ProtectionPanelBanner.kt",
    "AnimationLayer.kt",
)

private const val NOVA_COLORS_SOURCE_FILE = "NovaColors.kt"

/** The colors of tab groups. Not obfuscated. */
private const val TAB_GROUP_PALETTE_CLASS = "Lorg/mozilla/fenix/theme/TabGroupColorPalette;"

/** Colors that are part of the brand, not of the theme, and keep their original value. */
private val BRAND_COLOR_NAMES = setOf("ic_launcher_background")

private val logger = Logger.getLogger("AccentColorPatch")

@Suppress("unused")
val accentColorPatch = patch(
    name = "Custom accent color",
    description = "Replaces the purple accent color of Firefox with a color of your choice, " +
        "in the light, dark and private themes.",
    default = true,
) {
    compatibleWith(COMPATIBILITY_FIREFOX)

    val systemColors by booleanOption(
        key = "systemColors",
        default = true,
        title = "Use system colors (Material You)",
        description = "On Android 12 and newer, take the colors from the system palette, " +
            "like the system settings do: they follow the wallpaper or the colors picked in the system " +
            "settings, without patching again (restart Firefox after a change). " +
            "The accent color below is used on older Android versions.",
    )

    val accentColor by stringOption(
        key = "accentColor",
        default = "#2F6FE4",
        values = mapOf(
            "Blue" to "#2F6FE4",
            "Teal" to "#00897B",
            "Green" to "#2E8B3E",
            "Orange" to "#E8590C",
            "Red" to "#D32F2F",
            "Pink" to "#D81B60",
            "Gray" to "#6B6B76",
        ),
        title = "Accent color",
        description = "The color as #RRGGBB. Its hue and saturation are used; the lightness of every " +
            "tone of the Firefox palette is kept, so text stays readable in light and dark themes.",
        required = true,
        validator = { parseColorOrNull(it) != null },
    )

    val tintSurfaces by booleanOption(
        key = "tintSurfaces",
        default = true,
        title = "Tint surfaces",
        description = "Also recolor the violet-tinted grays of backgrounds and text, " +
            "including the dark violet background of private browsing. With system colors, " +
            "the backgrounds and surfaces also follow the neutral colors of the system.",
    )

    val keepPurpleTabGroup by booleanOption(
        key = "keepPurpleTabGroup",
        default = true,
        title = "Keep tab group colors",
        description = "Keep the colors of tab groups as they are: the 'purple' group stays purple. " +
            "If disabled, the purple and gray groups follow the theme colors.",
    )

    execute {
        val seed = parseColorOrNull(accentColor) ?: throw PatchException("Invalid accent color: $accentColor")
        val useSystemColors = systemColors != false
        val tint = tintSurfaces != false
        // The neutral grays only change with system colors: their static color is the original one.
        val remapper = ColorRemapper(seed and 0xFFFFFF, tint, includeNeutrals = tint && useSystemColors)
        logger.info { "Accent color ${formatColor(seed)}, palette mapping:\n${remapper.describe()}" }

        recolorResources(remapper, useSystemColors)

        val novaFields = recolorCompose(remapper, useSystemColors)
        if (keepPurpleTabGroup != false) restoreTabGroupColors(novaFields)
    }
}

// region Resources (Views: settings, dialogs, system bars, overscroll)

/**
 * Colors files whose colors also get an Android 12+ variant with system colors,
 * and the file of that variant. Firefox has no purple in its other qualified colors files.
 */
private val SYSTEM_COLOR_VARIANTS = mapOf(
    "res/values/colors.xml" to "res/values-v31/colors.xml",
    "res/values-night/colors.xml" to "res/values-night-v31/colors.xml",
)

private fun recolorResources(remapper: ColorRemapper, useSystemColors: Boolean) {
    var changed = 0
    // Variant file -> color name -> reference to a system color.
    val systemVariants = mutableMapOf<String, MutableMap<String, String>>()

    listDecodableFiles("res/values*/colors.xml").forEach { path ->
        resourceXml(path).use { colors ->
            val elements = colors.root.children("color")
            val values = elements.associate { it.attribute("name") to it.text }

            elements.forEach { color ->
                val name = color.attribute("name") ?: return@forEach
                val value = color.text

                if (name in BRAND_COLOR_NAMES) {
                    // Pin the color it resolves to now, before the colors it refers to change.
                    val resolved = resolve(value, values)
                    if (resolved != value && parseColorOrNull(resolved) != null) color.text = resolved
                    return@forEach
                }

                val argb = parseColorOrNull(value) ?: return@forEach
                val recolored = remapper.remap(argb) ?: return@forEach
                if (recolored != argb) {
                    color.text = formatColor(recolored)
                    changed++
                }

                // A color resource cannot add alpha to a reference, so translucent purples
                // keep the accent color also on Android 12+.
                val variant = SYSTEM_COLOR_VARIANTS[path]
                val palette = SystemColors.paletteOf(argb)
                if (useSystemColors && variant != null && palette != null && (argb ushr 24) == 0xFF) {
                    systemVariants.getOrPut(variant) { linkedMapOf() }[name] =
                        SystemColors.resourceReference(palette, argb)
                }
            }
        }
    }

    logger.info { "Recolored $changed color resources" }

    // Android 12+ variants: the same colors as references to the system palette.
    // copy = false adds the colors to the file of the APK, replacing those of the same name.
    systemVariants.forEach { (variant, colors) ->
        resourceXml(variant, copy = false).use { xml ->
            colors.forEach { (name, reference) ->
                xml.root.appendChild("color") {
                    setAttribute("name", name)
                    text = reference
                }
            }
        }
        logger.info { "Added ${colors.size} system colors to $variant" }
    }
}

private fun resolve(value: String, values: Map<String?, String>): String {
    var current = value
    repeat(10) {
        if (!current.startsWith("@color/")) return current
        current = values[current.removePrefix("@color/")] ?: return current
    }
    return current
}

// endregion

// region Bytecode (Compose UI)

/**
 * Replaces the purple color literals of the Compose color palettes.
 *
 * With [useSystemColors], every literal is followed by a call that returns the system color of the
 * same tone on Android 12+, and the recolored accent color otherwise.
 *
 * @return The static fields of NovaColors that held a purple, with their original packed Compose color.
 */
private fun recolorCompose(remapper: ColorRemapper, useSystemColors: Boolean): Map<FieldReference, Long> {
    val classes = mutableListOf<ClassDef>()
    classDefForEach { if (it.sourceFile in COLOR_SOURCE_FILES) classes += it }

    val novaClass = classes.firstOrNull { classDef ->
        classDef.sourceFile == NOVA_COLORS_SOURCE_FILE &&
            classDef.methods.any { findColorLiterals(it, remapper).isNotEmpty() }
    } ?: throw PatchException("No purple colors found in NovaColors. This version of Firefox is not supported.")

    // The helpers are added to NovaColors, which every patched class already uses.
    val host = mutableClassDefBy(novaClass)
    val dynamicColor = if (useSystemColors) SystemColors.addHelpers(host) else null

    val novaFields = mutableMapOf<FieldReference, Long>()
    var novaChanged = 0
    var changed = 0

    classes.forEach { classDef ->
        // Only make a class mutable when it has something to change.
        if (classDef.methods.none { method -> findColorLiterals(method, remapper).isNotEmpty() }) return@forEach

        val isNova = classDef === novaClass

        // A copy: helpers can be added to the class while its methods are patched.
        mutableClassDefBy(classDef).methods.toList().forEach methods@{ method ->
            val instructions = method.implementation?.instructions?.toList() ?: return@methods

            // From the last to the first, so inserted instructions do not move the next ones.
            findColorLiterals(method, remapper).sortedByDescending { it.index }.forEach { literal ->
                if (isNova) {
                    storedField(instructions, literal.index)?.let { novaFields[it] = packed(literal.original) }
                    novaChanged++
                }
                patchLiteral(method, literal, host, dynamicColor)
                changed++
            }
        }

        logger.info { "Recolored ${classDef.type} (${classDef.sourceFile})" }
    }

    logger.info {
        "Recolored $changed color literals, $novaChanged of them in NovaColors" +
            if (useSystemColors) ", with system colors on Android 12+" else ""
    }

    return novaFields
}

private fun patchLiteral(
    method: MutableMethod,
    literal: ColorLiteral,
    host: MutableClass,
    dynamicColor: String?,
) {
    val register = literal.register
    val palette = SystemColors.paletteOf(literal.original)

    when (literal.kind) {
        LiteralKind.ARGB_LONG -> {
            if (dynamicColor == null || palette == null) {
                method.replaceInstruction(
                    literal.index,
                    BuilderInstruction51l(Opcode.CONST_WIDE, register, literal.recolored.toLong() and 0xFFFFFFFFL),
                )
                return
            }
            // High 32 bits: the system tone. Low 32 bits: the fallback color.
            val key = SystemColors.dynamicKey(palette, literal.original)
            val encoded = (key.toLong() shl 32) or (literal.recolored.toLong() and 0xFFFFFFFFL)
            method.replaceInstruction(literal.index, BuilderInstruction51l(Opcode.CONST_WIDE, register, encoded))
            method.addInstructions(
                literal.index + 1,
                """
                    invoke-static/range { v$register .. v${register + 1} }, $dynamicColor
                    move-result-wide v$register
                """,
            )
        }

        LiteralKind.ARGB_INT -> {
            method.replaceInstruction(literal.index, BuilderInstruction31i(Opcode.CONST, register, literal.recolored))
            if (dynamicColor == null || palette == null) return

            val helper = SystemColors.addIntHelper(host, SystemColors.dynamicKey(palette, literal.original))
            method.addInstructions(
                literal.index + 1,
                """
                    invoke-static/range { v$register .. v$register }, $helper
                    move-result v$register
                """,
            )
        }

        // Not used by Firefox 162. Recolored without system colors.
        LiteralKind.PACKED -> method.replaceInstruction(
            literal.index,
            BuilderInstruction51l(Opcode.CONST_WIDE, register, packed(literal.recolored)),
        )
    }
}

private val WIDE_CONST_OPCODES = setOf(
    Opcode.CONST_WIDE_16,
    Opcode.CONST_WIDE_32,
    Opcode.CONST_WIDE,
    Opcode.CONST_WIDE_HIGH16,
)

private enum class LiteralKind {
    /** `const-wide vX, 0xAARRGGBB` for `Color(Long)`. */
    ARGB_LONG,

    /** `const vX, 0xAARRGGBB` for `Color(Int)`. */
    ARGB_INT,

    /** `const-wide vX, 0xAARRGGBB00000000`, a Compose color folded by R8. */
    PACKED,
}

private class ColorLiteral(
    val index: Int,
    val register: Int,
    val kind: LiteralKind,
    val original: Int,
    val recolored: Int,
)

/**
 * Finds the color literals of a method that [remapper] recolors.
 *
 * Compose compiles `Color(0xFF764EDD)` to `const-wide vX, 0xff764eddL` followed by a call to
 * `Color(J)J`, and `Color(0x66180E30)` (an Int) to `const vX, 0x66180e30` followed by `Color(I)J`.
 * A color that R8 folded into its packed form (ARGB << 32) is recognized as well.
 */
private fun findColorLiterals(method: Method, remapper: ColorRemapper): List<ColorLiteral> {
    val instructions = method.implementation?.instructions?.toList() ?: return emptyList()

    return instructions.mapIndexedNotNull { index, instruction ->
        val register = (instruction as? OneRegisterInstruction)?.registerA ?: return@mapIndexedNotNull null

        val (kind, argb) = when {
            // NarrowLiteralInstruction extends WideLiteralInstruction in dexlib2: check the opcode,
            // or a 32-bit `const` would be rewritten as a `const-wide` and fail verification.
            instruction.opcode in WIDE_CONST_OPCODES && instruction is WideLiteralInstruction -> {
                val value = instruction.wideLiteral
                when {
                    // 0xAARRGGBB with a visible alpha.
                    value in 0x01000000L..0xFFFFFFFFL -> LiteralKind.ARGB_LONG to value.toInt()
                    value != 0L && (value and 0xFFFFFFFFL) == 0L -> LiteralKind.PACKED to (value ushr 32).toInt()
                    else -> return@mapIndexedNotNull null
                }
            }

            instruction.opcode == Opcode.CONST && instruction is NarrowLiteralInstruction &&
                isColorFromInt(instructions.getOrNull(index + 1)) ->
                LiteralKind.ARGB_INT to instruction.narrowLiteral

            else -> return@mapIndexedNotNull null
        }

        val recolored = remapper.remap(argb) ?: return@mapIndexedNotNull null
        ColorLiteral(index, register, kind, argb, recolored)
    }
}

/** Whether the instruction is a call of `Color(I)J`. */
private fun isColorFromInt(instruction: Instruction?): Boolean {
    if (instruction?.opcode != Opcode.INVOKE_STATIC) return false
    val reference = (instruction as ReferenceInstruction).reference as? MethodReference ?: return false
    return reference.returnType == "J" && reference.parameterTypes.map { it.toString() } == listOf("I")
}

/** The static field the color created at [index] is stored in, if it is stored right after. */
private fun storedField(instructions: List<Instruction>, index: Int): FieldReference? =
    instructions.subList(index + 1, minOf(index + 6, instructions.size))
        .firstOrNull { it.opcode == Opcode.SPUT_WIDE }
        ?.let { (it as ReferenceInstruction).reference as FieldReference }

/** The Compose `Color` value of an sRGB color. */
private fun packed(argb: Int) = (argb.toLong() and 0xFFFFFFFFL) shl 32

/**
 * The tab group palette reads the purple of NovaColors. Puts the original purple back there,
 * so 'purple' tab groups stay purple.
 */
private fun restoreTabGroupColors(novaFields: Map<FieldReference, Long>) {
    val classDef = classDefByOrNull(TAB_GROUP_PALETTE_CLASS) ?: run {
        logger.warning("$TAB_GROUP_PALETTE_CLASS not found, tab group colors are not restored")
        return
    }

    fun originalOf(instruction: Instruction): Long? {
        if (instruction.opcode != Opcode.SGET_WIDE) return null
        val field = (instruction as ReferenceInstruction).reference as FieldReference
        return novaFields.entries.firstOrNull { (novaField, _) ->
            novaField.definingClass == field.definingClass && novaField.name == field.name
        }?.value
    }

    val hasPurple = classDef.methods.any { method ->
        method.implementation?.instructions?.any { originalOf(it) != null } == true
    }
    if (!hasPurple) return

    var restored = 0
    mutableClassDefBy(classDef).methods.forEach { method ->
        val instructions = method.implementation?.instructions?.toList() ?: return@forEach
        instructions.forEachIndexed { index, instruction ->
            val original = originalOf(instruction) ?: return@forEachIndexed
            val register = (instruction as OneRegisterInstruction).registerA
            method.replaceInstruction(index, BuilderInstruction51l(Opcode.CONST_WIDE, register, original))
            restored++
        }
    }

    logger.info { "Kept $restored purple colors of tab groups" }
}

// endregion
