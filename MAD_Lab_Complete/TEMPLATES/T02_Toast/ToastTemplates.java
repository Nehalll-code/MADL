package com.example.templates;

// ══════════════════════════════════════════════════════════════════════
// TEMPLATE T02: TOAST — All Types
// Copy the snippet you need anywhere in your activity
// ══════════════════════════════════════════════════════════════════════

import android.os.Bundle;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class ToastTemplates extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // ── 1. Short Toast ──
        Toast.makeText(this, "Short message", Toast.LENGTH_SHORT).show();

        // ── 2. Long Toast ──
        Toast.makeText(this, "Longer message shown for longer duration", Toast.LENGTH_LONG).show();

        // ── 3. Toast with variable ──
        String name = "Nehal";
        Toast.makeText(this, "Welcome, " + name + "!", Toast.LENGTH_SHORT).show();

        // ── 4. Toast at TOP of screen ──
        Toast toastTop = Toast.makeText(this, "Top Toast!", Toast.LENGTH_SHORT);
        toastTop.setGravity(Gravity.TOP | Gravity.CENTER_HORIZONTAL, 0, 100);
        toastTop.show();

        // ── 5. Toast at BOTTOM CENTER (default) ──
        Toast toastBottom = Toast.makeText(this, "Bottom Toast!", Toast.LENGTH_SHORT);
        toastBottom.setGravity(Gravity.BOTTOM | Gravity.CENTER_HORIZONTAL, 0, 100);
        toastBottom.show();

        // ── 6. Toast at CENTER of screen ──
        Toast toastCenter = Toast.makeText(this, "Center Toast!", Toast.LENGTH_SHORT);
        toastCenter.setGravity(Gravity.CENTER, 0, 0);
        toastCenter.show();

        // ── 7. Custom Toast with layout (needs toast_custom.xml) ──
        // LayoutInflater inflater = getLayoutInflater();
        // View layout = inflater.inflate(R.layout.toast_custom, null);
        // ((TextView) layout.findViewById(R.id.tvToastMsg)).setText("Custom Toast!");
        // ((ImageView) layout.findViewById(R.id.ivToastIcon)).setImageResource(R.drawable.ic_check);
        // Toast customToast = new Toast(this);
        // customToast.setView(layout);
        // customToast.setDuration(Toast.LENGTH_SHORT);
        // customToast.show();
    }
}
