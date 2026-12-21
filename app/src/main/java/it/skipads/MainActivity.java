package it.skipads;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.os.Bundle;
import android.provider.Settings;
import android.view.Gravity;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

public class MainActivity extends Activity {
    private TextView status;
    private Button btn;

    private int dp(int v) { return (int) (v * getResources().getDisplayMetrics().density); }

    private TextView text(CharSequence s, int size, String color, boolean bold) {
        TextView t = new TextView(this);
        t.setText(s);
        t.setTextSize(size);
        t.setTextColor(Color.parseColor(color));
        if (bold) t.setTypeface(Typeface.DEFAULT_BOLD);
        return t;
    }

    @Override protected void onCreate(Bundle b) {
        super.onCreate(b);
        LinearLayout l = new LinearLayout(this);
        l.setOrientation(LinearLayout.VERTICAL);
        l.setGravity(Gravity.CENTER_HORIZONTAL);
        l.setPadding(dp(28), dp(48), dp(28), dp(28));

        TextView title = text("Skip Ads YT", 30, "#FFFFFF", true);
        title.setGravity(Gravity.CENTER);

        status = text("", 16, "#FFFFFF", false);
        status.setGravity(Gravity.CENTER);
        status.setPadding(dp(16), dp(8), dp(16), dp(8));
        LinearLayout.LayoutParams sp = new LinearLayout.LayoutParams(-2, -2);
        sp.topMargin = dp(20);

        TextView info = text(getString(R.string.info), 15, "#B0B0B0", false);
        info.setGravity(Gravity.CENTER);
        LinearLayout.LayoutParams ip = new LinearLayout.LayoutParams(-1, -2);
        ip.topMargin = dp(20);
        ip.bottomMargin = dp(32);

        btn = new Button(this);
        btn.setAllCaps(false);
        btn.setTextSize(17);
        btn.setTextColor(Color.WHITE);
        btn.setTypeface(Typeface.DEFAULT_BOLD);
        btn.setOnClickListener(v -> openServiceSettings());
        LinearLayout.LayoutParams bp = new LinearLayout.LayoutParams(-1, dp(56));

        TextView tt = text(getString(R.string.tut_title), 17, "#FFFFFF", true);
        LinearLayout.LayoutParams tp = new LinearLayout.LayoutParams(-1, -2);
        tp.topMargin = dp(36);
        TextView ts = text(getString(R.string.tut_steps), 15, "#B0B0B0", false);
        ts.setLineSpacing(0, 1.15f);
        LinearLayout.LayoutParams tsp = new LinearLayout.LayoutParams(-1, -2);
        tsp.topMargin = dp(8);

        l.addView(title);
        l.addView(status, sp);
        l.addView(info, ip);
        l.addView(btn, bp);
        l.addView(tt, tp);
        l.addView(ts, tsp);

        ScrollView sv = new ScrollView(this);
        sv.setBackgroundColor(Color.parseColor("#121212"));
        sv.setFillViewport(true);
        sv.addView(l);
        sv.setOnApplyWindowInsetsListener((v, ins) -> {
            v.setPadding(0, ins.getSystemWindowInsetTop(), 0, ins.getSystemWindowInsetBottom());
            return ins;
        });
        setContentView(sv);
    }

    private void openServiceSettings() {
        String flat = new ComponentName(this, SkipService.class).flattenToString();
        try {
            Intent i = new Intent("android.settings.ACCESSIBILITY_DETAILS_SETTINGS");
            i.putExtra(Intent.EXTRA_COMPONENT_NAME, flat);
            startActivity(i);
            return;
        } catch (Exception ignored) { }
        try {
            Intent i = new Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS);
            Bundle args = new Bundle();
            args.putString(":settings:fragment_args_key", flat);
            i.putExtra(":settings:fragment_args_key", flat);
            i.putExtra(":settings:show_fragment_args", args);
            startActivity(i);
        } catch (Exception e) {
            startActivity(new Intent(Settings.ACTION_SETTINGS));
        }
    }

    @Override protected void onResume() {
        super.onResume();
        boolean on = isEnabled();
        GradientDrawable pill = new GradientDrawable();
        pill.setCornerRadius(dp(20));
        pill.setColor(Color.parseColor(on ? "#1B5E20" : "#7F1D1D"));
        status.setBackground(pill);
        status.setText("\u25CF  " + getString(on ? R.string.status_on : R.string.status_off));

        GradientDrawable bg = new GradientDrawable();
        bg.setCornerRadius(dp(28));
        bg.setColor(Color.parseColor(on ? "#37474F" : "#E53935"));
        btn.setBackground(bg);
        btn.setText(on ? R.string.btn_on : R.string.btn_off);
    }

    private boolean isEnabled() {
        String s = Settings.Secure.getString(getContentResolver(), Settings.Secure.ENABLED_ACCESSIBILITY_SERVICES);
        return s != null && s.contains(getPackageName() + "/" + SkipService.class.getName());
    }
}

