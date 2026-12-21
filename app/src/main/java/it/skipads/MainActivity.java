package it.skipads;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.provider.Settings;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

public class MainActivity extends Activity {
    @Override protected void onCreate(Bundle b) {
        super.onCreate(b);
        LinearLayout l = new LinearLayout(this);
        l.setOrientation(LinearLayout.VERTICAL);
        l.setPadding(48, 96, 48, 48);
        TextView t = new TextView(this);
        t.setText("Attiva \"Skip Ads YT\" in Accessibilità: preme da solo \"Salta annuncio\" nell'app YouTube.");
        t.setTextSize(18);
        Button bt = new Button(this);
        bt.setText("Apri impostazioni Accessibilità");
        bt.setOnClickListener(v -> startActivity(new Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS)));
        l.addView(t); l.addView(bt);
        setContentView(l);
    }
}
