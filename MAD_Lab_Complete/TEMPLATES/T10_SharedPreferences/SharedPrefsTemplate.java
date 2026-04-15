package com.example.templates;

// ══════════════════════════════════════════════════════════════════════
// TEMPLATE T10: SHARED PREFERENCES
// Store/retrieve small data: login state, settings, user info
// ══════════════════════════════════════════════════════════════════════

import android.content.*;
import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

public class SharedPrefsTemplate extends AppCompatActivity {

    // Define keys as constants — avoid typos
    private static final String PREFS_NAME   = "MyAppPrefs";
    private static final String KEY_NAME     = "user_name";
    private static final String KEY_EMAIL    = "user_email";
    private static final String KEY_LOGGED_IN = "is_logged_in";
    private static final String KEY_THEME    = "dark_mode";
    private static final String KEY_FIRST_LAUNCH = "first_launch";
    private static final String KEY_SCORE   = "high_score";

    SharedPreferences prefs;
    SharedPreferences.Editor editor;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_sharedprefs);

        // ── Initialize ──
        prefs  = getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
        editor = prefs.edit();

        // ═══════════════════════════════════════════
        // WRITE / SAVE data
        // ═══════════════════════════════════════════
        editor.putString("user_name",    "Nehal Verma");
        editor.putString("user_email",   "nehal@mit.edu");
        editor.putBoolean("is_logged_in", true);
        editor.putBoolean("dark_mode",    false);
        editor.putInt("high_score",       1500);
        editor.putFloat("gpa",            8.5f);
        editor.apply(); // async save — use .commit() if you need synchronous


        // ═══════════════════════════════════════════
        // READ / RETRIEVE data (with defaults)
        // ═══════════════════════════════════════════
        String  name      = prefs.getString("user_name",    "Guest");
        String  email     = prefs.getString("user_email",   "");
        boolean loggedIn  = prefs.getBoolean("is_logged_in", false);
        boolean darkMode  = prefs.getBoolean("dark_mode",   false);
        int     score     = prefs.getInt("high_score",       0);
        float   gpa       = prefs.getFloat("gpa",           0.0f);

        Toast.makeText(this, "Welcome back " + name, Toast.LENGTH_SHORT).show();


        // ═══════════════════════════════════════════
        // CHECK FIRST LAUNCH
        // ═══════════════════════════════════════════
        boolean isFirst = prefs.getBoolean(KEY_FIRST_LAUNCH, true);
        if (isFirst) {
            // Show intro / tutorial
            Toast.makeText(this, "First time! Showing tutorial...", Toast.LENGTH_LONG).show();
            editor.putBoolean(KEY_FIRST_LAUNCH, false).apply();
        }


        // ═══════════════════════════════════════════
        // AUTO-SAVE on text change (live)
        // ═══════════════════════════════════════════
        EditText etName = findViewById(R.id.etName);
        etName.setText(prefs.getString(KEY_NAME, ""));
        etName.addTextChangedListener(new android.text.TextWatcher() {
            @Override public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            @Override public void onTextChanged(CharSequence s, int start, int before, int count) {
                editor.putString(KEY_NAME, s.toString()).apply();
            }
            @Override public void afterTextChanged(android.text.Editable s) {}
        });


        // ═══════════════════════════════════════════
        // DELETE specific key
        // ═══════════════════════════════════════════
        // editor.remove("user_name").apply();


        // ═══════════════════════════════════════════
        // CLEAR ALL preferences (logout)
        // ═══════════════════════════════════════════
        Button btnLogout = findViewById(R.id.btnLogout);
        btnLogout.setOnClickListener(v -> {
            editor.clear().apply();
            Toast.makeText(this, "Logged out, prefs cleared", Toast.LENGTH_SHORT).show();
        });


        // ═══════════════════════════════════════════
        // LOGIN SESSION PATTERN
        // ═══════════════════════════════════════════
        // In SplashActivity / MainActivity onCreate:
        // if (prefs.getBoolean("is_logged_in", false)) {
        //     startActivity(new Intent(this, HomeActivity.class));
        //     finish(); // don't show login again
        // }
    }

    // ── Save on pause (auto-save when user leaves screen) ──
    @Override
    protected void onPause() {
        super.onPause();
        EditText etName = findViewById(R.id.etName);
        if (etName != null)
            prefs.edit().putString(KEY_NAME, etName.getText().toString()).apply();
    }
}
