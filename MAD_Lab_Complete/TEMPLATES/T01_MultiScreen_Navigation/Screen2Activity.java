package com.example.templates;

import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class Screen2Activity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_screen2);

        // ── Receive data from previous screen ──
        String name = getIntent().getStringExtra("user_name");
        int age     = getIntent().getIntExtra("user_age", 0);
        String val  = getIntent().getStringExtra("key_name");

        TextView tvInfo = findViewById(R.id.tvInfo);
        tvInfo.setText("Name: " + name + "\nAge: " + age + "\nVal: " + val);

        // ── Back button ──
        findViewById(R.id.btnBack).setOnClickListener(v -> finish());
    }
}
