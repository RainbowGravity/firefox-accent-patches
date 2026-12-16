package app.fxaccent;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.view.WindowInsetsController;
import android.view.animation.PathInterpolator;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;

/**
 * Asks before Firefox restarts with new colors, as a dialog of Material 3 over the screen: after Apply in the
 * colors screen, and for "Update colors" in Settings. Restart starts RestartActivity; Cancel or a tap outside
 * leave Firefox as it is, and a palette applied then shows at the next start. Built in code, in the palette
 * Firefox gets after the restart.
 */
public final class RestartConfirmActivity extends Activity {

    private static final String RESTART_ACTIVITY = "app.fxaccent.RestartActivity";

    private FrameLayout root;
    private LinearLayout dialog;
    private boolean closing;

    @Override
    protected void attachBaseContext(Context base) {
        super.attachBaseContext(PaletteActivity.withFirefoxTheme(base));
    }

    @Override
    protected void onCreate(Bundle state) {
        super.onCreate(state);
        int sdk = Build.VERSION.SDK_INT;
        boolean dark = (getResources().getConfiguration().uiMode & Configuration.UI_MODE_NIGHT_MASK)
                == Configuration.UI_MODE_NIGHT_YES;
        // The palette of the next start: the one picked, else the one of the system.
        int seed = FxPalette.pickedSeed(this);
        String style = FxPalette.pickedStyle(this);
        if (seed < 0) seed = FxPalette.systemSeed(this);
        if (style == null) style = FxPalette.systemStyle(this);
        PaletteActivity.Colors colors = new PaletteActivity.Colors(Palette.scheme(seed, style, dark, sdk));

        Window window = getWindow();
        // The dialog animates itself: no window animation.
        window.setWindowAnimations(0);
        window.setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
        // The scrim goes under the bars too: the window draws them, transparent.
        window.addFlags(WindowManager.LayoutParams.FLAG_DRAWS_SYSTEM_BAR_BACKGROUNDS);
        window.clearFlags(WindowManager.LayoutParams.FLAG_TRANSLUCENT_STATUS
                | WindowManager.LayoutParams.FLAG_TRANSLUCENT_NAVIGATION);
        window.getAttributes().layoutInDisplayCutoutMode =
                WindowManager.LayoutParams.LAYOUT_IN_DISPLAY_CUTOUT_MODE_SHORT_EDGES;
        window.setStatusBarColor(Color.TRANSPARENT);
        window.setNavigationBarColor(Color.TRANSPARENT);

        // The scrim: a tap on it cancels, like outside any dialog.
        root = new FrameLayout(this);
        root.setBackgroundColor(withAlpha(Color.BLACK, 0.32f));
        root.setOnClickListener(view -> close(false));

        dialog = new LinearLayout(this);
        dialog.setOrientation(LinearLayout.VERTICAL);
        dialog.setPadding(dp(24), dp(24), dp(24), dp(18));
        dialog.setBackground(shape(colors.surfaceContainerHigh, dp(28)));
        dialog.setClickable(true);

        View icon = new RestartIcon(this, colors.secondary);
        LinearLayout.LayoutParams iconParams = new LinearLayout.LayoutParams(dp(24), dp(24));
        iconParams.gravity = Gravity.CENTER_HORIZONTAL;
        dialog.addView(icon, iconParams);

        TextView title = text(24, false, colors.onSurface);
        title.setText(string(this, "fxaccent_restart_confirm_title", "Restart Firefox?"));
        title.setGravity(Gravity.CENTER);
        LinearLayout.LayoutParams titleParams = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        titleParams.topMargin = dp(16);
        dialog.addView(title, titleParams);

        TextView message = text(14, false, colors.onSurfaceVariant);
        message.setText(string(this, "fxaccent_restart_confirm_message",
                "Firefox restarts with the new colors. Private tabs close."));
        message.setLineSpacing(dp(4), 1f);
        LinearLayout.LayoutParams messageParams = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        messageParams.topMargin = dp(16);
        dialog.addView(message, messageParams);

        LinearLayout buttons = new LinearLayout(this);
        buttons.setGravity(Gravity.END | Gravity.CENTER_VERTICAL);
        TextView cancel = button(string(this, "fxaccent_restart_confirm_cancel", "Cancel"), colors.primary);
        cancel.setOnClickListener(view -> close(false));
        buttons.addView(cancel, new LinearLayout.LayoutParams(ViewGroup.LayoutParams.WRAP_CONTENT, dp(40)));
        TextView restart = button(string(this, "fxaccent_restart", "Restart"), colors.primary);
        restart.setOnClickListener(view -> close(true));
        LinearLayout.LayoutParams restartParams =
                new LinearLayout.LayoutParams(ViewGroup.LayoutParams.WRAP_CONTENT, dp(40));
        restartParams.setMarginStart(dp(8));
        buttons.addView(restart, restartParams);
        LinearLayout.LayoutParams buttonsParams = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        buttonsParams.topMargin = dp(18);
        dialog.addView(buttons, buttonsParams);

        // 280 to 560 dp wide, 24 dp from the edges at least: the size of the dialogs of Material 3.
        int screen = getResources().getConfiguration().screenWidthDp;
        int width = Math.max(Math.min(280, screen - 48), Math.min(560, screen - 48));
        FrameLayout.LayoutParams dialogParams =
                new FrameLayout.LayoutParams(dp(width), ViewGroup.LayoutParams.WRAP_CONTENT, Gravity.CENTER);
        root.addView(dialog, dialogParams);
        setContentView(root);
        // The bars over the scrim: drawn behind, in the theme. Once the window has its views.
        if (sdk >= Build.VERSION_CODES.R) {
            window.setDecorFitsSystemWindows(false);
            window.setNavigationBarContrastEnforced(false);
            WindowInsetsController controller = window.getInsetsController();
            if (controller != null) {
                int light = WindowInsetsController.APPEARANCE_LIGHT_STATUS_BARS
                        | WindowInsetsController.APPEARANCE_LIGHT_NAVIGATION_BARS;
                controller.setSystemBarsAppearance(dark ? 0 : light, light);
            }
        } else {
            root.setSystemUiVisibility(View.SYSTEM_UI_FLAG_LAYOUT_STABLE
                    | View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN | View.SYSTEM_UI_FLAG_LAYOUT_HIDE_NAVIGATION);
        }

        // In: the scrim fades, the dialog grows a little from the middle.
        PathInterpolator emphasized = new PathInterpolator(0.05f, 0.7f, 0.1f, 1f);
        root.setAlpha(0f);
        root.animate().alpha(1f).setDuration(200).start();
        dialog.setScaleX(0.9f);
        dialog.setScaleY(0.9f);
        dialog.animate().scaleX(1f).scaleY(1f).setInterpolator(emphasized).setDuration(300).start();
    }

    @Override
    public void onBackPressed() {
        close(false);
    }

    /** Fades out, then restarts Firefox or only closes. */
    private void close(boolean restart) {
        if (closing) return;
        closing = true;
        if (restart) {
            try {
                startActivity(new Intent().setClassName(this, RESTART_ACTIVITY));
            } catch (Exception e) {
                // Applies at the next start then.
            }
        }
        root.animate().alpha(0f).setDuration(150).setListener(new AnimatorListenerAdapter() {
            @Override
            public void onAnimationEnd(Animator animation) {
                finish();
                overridePendingTransition(0, 0);
            }
        }).start();
    }

    // region Views

    private TextView text(float size, boolean medium, int color) {
        TextView view = new TextView(this);
        view.setTextSize(TypedValue.COMPLEX_UNIT_SP, size);
        view.setTextColor(color);
        if (medium) view.setTypeface(Typeface.create("sans-serif-medium", Typeface.NORMAL));
        return view;
    }

    /** A text button of Material 3. */
    private TextView button(String label, int color) {
        TextView view = text(14, true, color);
        view.setText(label);
        view.setGravity(Gravity.CENTER);
        view.setSingleLine(true);
        view.setPadding(dp(12), 0, dp(12), 0);
        view.setMinWidth(dp(48));
        GradientDrawable mask = shape(Color.WHITE, dp(20));
        view.setBackground(new RippleDrawable(ColorStateList.valueOf(withAlpha(color, 0.12f)), null, mask));
        return view;
    }

    private int dp(float value) {
        return Math.round(TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP, value, getResources().getDisplayMetrics()));
    }

    private static String string(Context context, String name, String fallback) {
        int id = context.getResources().getIdentifier(name, "string", context.getPackageName());
        if (id != 0) {
            try {
                return context.getString(id);
            } catch (Exception ignored) {
                // The fallback.
            }
        }
        return fallback;
    }

    private static GradientDrawable shape(int color, float radius) {
        GradientDrawable drawable = new GradientDrawable();
        drawable.setColor(color);
        drawable.setCornerRadius(radius);
        return drawable;
    }

    private static int withAlpha(int color, float alpha) {
        return (Math.round(alpha * 255) << 24) | (color & 0xFFFFFF);
    }

    /** The restart icon: a circular arrow. */
    static final class RestartIcon extends View {
        private final Paint paint = new Paint(Paint.ANTI_ALIAS_FLAG);
        private final RectF oval = new RectF();
        private final Path head = new Path();

        RestartIcon(Context context, int color) {
            super(context);
            paint.setColor(color);
            paint.setStrokeCap(Paint.Cap.ROUND);
        }

        @Override
        protected void onDraw(Canvas canvas) {
            float size = Math.min(getWidth(), getHeight());
            float stroke = size / 12f;
            float cx = getWidth() / 2f, cy = getHeight() / 2f;
            float radius = size * 0.34f;
            // An open circle from the top, clockwise, ending a little before the top again.
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeWidth(stroke);
            oval.set(cx - radius, cy - radius, cx + radius, cy + radius);
            canvas.drawArc(oval, -60, 300, false, paint);
            // The arrow head at the start of the circle, pointing along it.
            double angle = Math.toRadians(-60);
            float x = cx + (float) (radius * Math.cos(angle));
            float y = cy + (float) (radius * Math.sin(angle));
            float h = size * 0.2f;
            head.reset();
            head.moveTo(x + h * 0.15f, y - h * 0.95f);
            head.lineTo(x + h * 0.15f, y + h * 0.25f);
            head.lineTo(x - h * 0.95f, y + h * 0.05f);
            head.close();
            paint.setStyle(Paint.Style.FILL);
            canvas.save();
            canvas.rotate(-30, x, y);
            canvas.drawPath(head, paint);
            canvas.restore();
        }
    }

    // endregion
}
