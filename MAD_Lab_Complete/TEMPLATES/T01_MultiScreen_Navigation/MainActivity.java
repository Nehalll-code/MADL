package com.example.templates;

// ══════════════════════════════════════════════════════════════════════
// TEMPLATE T01: MULTI-SCREEN NAVIGATION (6 Screens)
// Use this whenever question asks for multiple screens / navigation
// Replace "Screen1Activity", "Screen2Activity" etc. with your activity names
// ══════════════════════════════════════════════════════════════════════

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // ── Navigate to Screen 2 ──
        Button btnToScreen2 = findViewById(R.id.btnToScreen2);
        btnToScreen2.setOnClickListener(v -> {
            Intent intent = new Intent(this, Screen2Activity.class);
            // Optional: pass data to next screen
            intent.putExtra("key_name", "value_here");
            intent.putExtra("user_name", "Nehal");
            intent.putExtra("user_age", 21);
            startActivity(intent);
        });

        // ── Navigate to Screen 3 ──
        Button btnToScreen3 = findViewById(R.id.btnToScreen3);
        btnToScreen3.setOnClickListener(v ->
                startActivity(new Intent(this, Screen3Activity.class)));
    }
}
