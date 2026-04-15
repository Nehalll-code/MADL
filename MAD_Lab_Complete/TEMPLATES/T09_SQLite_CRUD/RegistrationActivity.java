package com.example.templates;

// ══════════════════════════════════════════════════════════════════════
// TEMPLATE T09b: SQLite Usage Activity (Register + Login + List)
// ══════════════════════════════════════════════════════════════════════

import android.content.Intent;
import android.database.Cursor;
import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.*;
import java.util.*;

public class RegistrationActivity extends AppCompatActivity {

    DatabaseHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_registration);

        db = new DatabaseHelper(this);

        EditText etName  = findViewById(R.id.etName);
        EditText etEmail = findViewById(R.id.etEmail);
        EditText etPhone = findViewById(R.id.etPhone);
        EditText etPass  = findViewById(R.id.etPassword);
        Button btnRegister = findViewById(R.id.btnRegister);
        Button btnViewAll  = findViewById(R.id.btnViewAll);

        // ── REGISTER (INSERT) ──
        btnRegister.setOnClickListener(v -> {
            String name  = etName.getText().toString().trim();
            String email = etEmail.getText().toString().trim();
            String phone = etPhone.getText().toString().trim();
            String pass  = etPass.getText().toString().trim();

            if (name.isEmpty())  { etName.setError("Required!"); return; }
            if (email.isEmpty()) { etEmail.setError("Required!"); return; }
            if (pass.isEmpty())  { etPass.setError("Required!"); return; }

            long id = db.insertUser(name, email, phone, pass);
            if (id > 0) {
                Toast.makeText(this, "✅ Registered! ID: " + id, Toast.LENGTH_SHORT).show();
                // Navigate to home / next screen
                Intent i = new Intent(this, HomeActivity.class);
                i.putExtra("user_name", name);
                startActivity(i);
            } else {
                Toast.makeText(this, "❌ Registration failed (email may exist)", Toast.LENGTH_LONG).show();
            }
        });

        // ── VIEW ALL USERS ──
        btnViewAll.setOnClickListener(v -> {
            Cursor c = db.getAllUsers();
            if (c.getCount() == 0) {
                Toast.makeText(this, "No users found!", Toast.LENGTH_SHORT).show();
                return;
            }
            StringBuilder sb = new StringBuilder();
            while (c.moveToNext()) {
                sb.append("ID: ").append(c.getInt(0))
                  .append(" | ").append(c.getString(1))
                  .append(" | ").append(c.getString(2))
                  .append("\n");
            }
            c.close();
            new AlertDialog.Builder(this)
                    .setTitle("All Users (" + db.getUserCount() + ")")
                    .setMessage(sb.toString())
                    .setPositiveButton("OK", null)
                    .show();
        });
    }
}


// ══════════════════════════════════════════════════════════════════════
// LOGIN ACTIVITY — checks credentials from DB
// ══════════════════════════════════════════════════════════════════════
class LoginActivity extends AppCompatActivity {

    DatabaseHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        db = new DatabaseHelper(this);

        EditText etEmail = findViewById(R.id.etEmail);
        EditText etPass  = findViewById(R.id.etPassword);
        Button btnLogin  = findViewById(R.id.btnLogin);

        btnLogin.setOnClickListener(v -> {
            String email = etEmail.getText().toString().trim();
            String pass  = etPass.getText().toString().trim();

            if (email.isEmpty() || pass.isEmpty()) {
                Toast.makeText(this, "Enter email and password", Toast.LENGTH_SHORT).show();
                return;
            }

            if (db.checkLogin(email, pass)) {
                Toast.makeText(this, "✅ Login successful!", Toast.LENGTH_SHORT).show();
                startActivity(new Intent(this, HomeActivity.class));
                finish();
            } else {
                Toast.makeText(this, "❌ Invalid credentials", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
