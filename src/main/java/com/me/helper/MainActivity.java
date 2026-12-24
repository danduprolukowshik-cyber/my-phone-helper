package com.me.helper;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.provider.Settings;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.Toast;

public class MainActivity extends Activity {
    @Override
    protected void onCreate(Bundle saved) {
        super.onCreate(saved);
        LinearLayout page = new LinearLayout(this);
        page.setOrientation(LinearLayout.VERTICAL);

        Button turnOn = new Button(this);
        turnOn.setText("1. Turn on helper");
        turnOn.setOnClickListener(v ->
            startActivity(new Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS)));

        Button test = new Button(this);
        test.setText("2. Test the helper");
        test.setOnClickListener(v -> {
            if (HelperService.running == null) {
                Toast.makeText(this, "Turn on the helper first", Toast.LENGTH_SHORT).show();
            } else {
                HelperService.running.tap("Tap me");
            }
        });

        Button target = new Button(this);
        target.setText("Tap me");
        target.setOnClickListener(v ->
            Toast.makeText(this, "The helper works!", Toast.LENGTH_LONG).show());

        page.addView(turnOn);
        page.addView(test);
        page.addView(target);
        setContentView(page);
    }
}
