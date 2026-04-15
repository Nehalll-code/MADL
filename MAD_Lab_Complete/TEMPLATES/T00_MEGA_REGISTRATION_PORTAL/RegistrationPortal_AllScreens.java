package com.example.templates;

// ══════════════════════════════════════════════════════════════════════
// MEGA TEMPLATE: REGISTRATION PORTAL
// Features: 6 screens, SQLite, SharedPrefs, Spinner, DatePicker,
//           RadioButton, CheckBox, SeekBar, Toast, Popup, ListView
// ADAPT THIS for any "portal" / "booking" / "management" question
// ══════════════════════════════════════════════════════════════════════

// ────────────────────────────────────────────────────────
// SCREEN 1: SplashActivity.java
// ────────────────────────────────────────────────────────

import android.app.DatePickerDialog;
import android.content.*;
import android.database.Cursor;
import android.os.Bundle;
import android.os.Handler;
import android.view.*;
import android.widget.*;
import androidx.appcompat.app.*;
import java.util.*;

class SplashActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);

        SharedPreferences prefs = getSharedPreferences("AppPrefs", MODE_PRIVATE);
        boolean loggedIn = prefs.getBoolean("is_logged_in", false);

        new Handler().postDelayed(() -> {
            Intent i = loggedIn
                    ? new Intent(this, HomeActivity.class)
                    : new Intent(this, LoginActivity.class);
            startActivity(i);
            finish();
        }, 2000); // 2 second splash
    }
}

// ────────────────────────────────────────────────────────
// SCREEN 2: LoginActivity.java
// ────────────────────────────────────────────────────────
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
        Button btnGoReg  = findViewById(R.id.btnGoRegister);

        btnLogin.setOnClickListener(v -> {
            String email = etEmail.getText().toString().trim();
            String pass  = etPass.getText().toString().trim();
            if (email.isEmpty()) { etEmail.setError("Required!"); return; }
            if (pass.isEmpty())  { etPass.setError("Required!"); return; }

            if (db.checkLogin(email, pass)) {
                // Save login state
                getSharedPreferences("AppPrefs", MODE_PRIVATE)
                        .edit().putBoolean("is_logged_in", true)
                        .putString("user_email", email).apply();

                Toast.makeText(this, "✅ Login successful!", Toast.LENGTH_SHORT).show();
                startActivity(new Intent(this, HomeActivity.class));
                finish();
            } else {
                Toast.makeText(this, "❌ Invalid credentials", Toast.LENGTH_LONG).show();
            }
        });

        btnGoReg.setOnClickListener(v ->
                startActivity(new Intent(this, RegistrationActivity.class)));
    }
}

// ────────────────────────────────────────────────────────
// SCREEN 3: RegistrationActivity.java
// ────────────────────────────────────────────────────────
class RegistrationActivity extends AppCompatActivity {
    DatabaseHelper db;
    String selectedDate = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_registration);
        db = new DatabaseHelper(this);

        EditText etName    = findViewById(R.id.etName);
        EditText etEmail   = findViewById(R.id.etEmail);
        EditText etPhone   = findViewById(R.id.etPhone);
        EditText etPass    = findViewById(R.id.etPassword);
        Spinner  spCity    = findViewById(R.id.spCity);
        RadioGroup rgGender = findViewById(R.id.rgGender);
        CheckBox cbTerms   = findViewById(R.id.cbTerms);
        Button   btnDOB    = findViewById(R.id.btnDOB);
        TextView tvDOB     = findViewById(R.id.tvDOB);
        SeekBar  seekAge   = findViewById(R.id.seekAge);
        TextView tvAge     = findViewById(R.id.tvAge);
        Button   btnRegister = findViewById(R.id.btnRegister);

        // Spinner
        String[] cities = {"Bangalore", "Mumbai", "Delhi", "Chennai", "Hyderabad", "Manipal"};
        spCity.setAdapter(new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_dropdown_item, cities));

        // SeekBar for age
        seekAge.setMax(62); // 18 to 80
        seekAge.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override public void onProgressChanged(SeekBar s, int p, boolean f) {
                tvAge.setText("Age: " + (p + 18));
            }
            @Override public void onStartTrackingTouch(SeekBar s) {}
            @Override public void onStopTrackingTouch(SeekBar s) {}
        });

        // DatePicker for DOB
        Calendar cal = Calendar.getInstance();
        btnDOB.setOnClickListener(v -> new DatePickerDialog(this,
                (view, y, m, d) -> {
                    selectedDate = d + "/" + (m + 1) + "/" + y;
                    tvDOB.setText("DOB: " + selectedDate);
                },
                cal.get(Calendar.YEAR) - 20,
                cal.get(Calendar.MONTH),
                cal.get(Calendar.DAY_OF_MONTH)).show());

        // Register button
        btnRegister.setOnClickListener(v -> {
            String name  = etName.getText().toString().trim();
            String email = etEmail.getText().toString().trim();
            String phone = etPhone.getText().toString().trim();
            String pass  = etPass.getText().toString().trim();

            // Validation
            if (name.isEmpty())  { etName.setError("Required!"); return; }
            if (email.isEmpty()) { etEmail.setError("Required!"); return; }
            if (pass.isEmpty())  { etPass.setError("Required!"); return; }
            if (!cbTerms.isChecked()) {
                Toast.makeText(this, "Please accept terms!", Toast.LENGTH_SHORT).show();
                return;
            }

            // Get gender
            int genderId = rgGender.getCheckedRadioButtonId();
            String gender = genderId == -1 ? "Not specified" :
                    ((RadioButton) findViewById(genderId)).getText().toString();

            long id = db.insertUser(name, email, phone, pass);
            if (id > 0) {
                Toast.makeText(this, "✅ Registered successfully!", Toast.LENGTH_SHORT).show();
                // Pass data to confirmation screen
                Intent intent = new Intent(this, ConfirmationActivity.class);
                intent.putExtra("name",   name);
                intent.putExtra("email",  email);
                intent.putExtra("phone",  phone);
                intent.putExtra("city",   spCity.getSelectedItem().toString());
                intent.putExtra("gender", gender);
                intent.putExtra("dob",    selectedDate);
                intent.putExtra("age",    seekAge.getProgress() + 18);
                startActivity(intent);
            } else {
                Toast.makeText(this, "❌ Email already registered!", Toast.LENGTH_LONG).show();
            }
        });
    }
}

// ────────────────────────────────────────────────────────
// SCREEN 4: ConfirmationActivity.java
// ────────────────────────────────────────────────────────
class ConfirmationActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_confirmation);

        String name   = getIntent().getStringExtra("name");
        String email  = getIntent().getStringExtra("email");
        String phone  = getIntent().getStringExtra("phone");
        String city   = getIntent().getStringExtra("city");
        String gender = getIntent().getStringExtra("gender");
        String dob    = getIntent().getStringExtra("dob");
        int    age    = getIntent().getIntExtra("age", 0);

        String summary =
                "Name   : " + name   + "\n" +
                "Email  : " + email  + "\n" +
                "Phone  : " + phone  + "\n" +
                "City   : " + city   + "\n" +
                "Gender : " + gender + "\n" +
                "DOB    : " + dob    + "\n" +
                "Age    : " + age;

        ((TextView) findViewById(R.id.tvSummary)).setText(summary);

        // Confirm button → go to Home
        findViewById(R.id.btnConfirm).setOnClickListener(v -> {
            Toast.makeText(this, "Welcome, " + name + "! 🎉", Toast.LENGTH_SHORT).show();
            startActivity(new Intent(this, HomeActivity.class));
            finish();
        });

        // Edit button → go back
        findViewById(R.id.btnEdit).setOnClickListener(v -> finish());
    }
}

// ────────────────────────────────────────────────────────
// SCREEN 5: HomeActivity.java
// ────────────────────────────────────────────────────────
class HomeActivity extends AppCompatActivity {
    DatabaseHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);
        db = new DatabaseHelper(this);

        SharedPreferences prefs = getSharedPreferences("AppPrefs", MODE_PRIVATE);
        String email = prefs.getString("user_email", "");

        // Show options menu
        // Navigate to different screens via buttons
        findViewById(R.id.btnViewUsers).setOnClickListener(v ->
                startActivity(new Intent(this, UsersListActivity.class)));

        findViewById(R.id.btnProfile).setOnClickListener(v ->
                startActivity(new Intent(this, ProfileActivity.class)));

        // Logout
        findViewById(R.id.btnLogout).setOnClickListener(v ->
                new AlertDialog.Builder(this)
                        .setTitle("Logout")
                        .setMessage("Are you sure?")
                        .setPositiveButton("Yes", (d, w) -> {
                            prefs.edit().clear().apply();
                            startActivity(new Intent(this, LoginActivity.class));
                            finish();
                        })
                        .setNegativeButton("No", null)
                        .show());
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.options_menu, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == R.id.menuSettings)
            startActivity(new Intent(this, SettingsActivity.class));
        return super.onOptionsItemSelected(item);
    }
}

// ────────────────────────────────────────────────────────
// SCREEN 6: UsersListActivity.java
// ────────────────────────────────────────────────────────
class UsersListActivity extends AppCompatActivity {
    DatabaseHelper db;
    List<String> userList = new ArrayList<>();
    List<Integer> userIds = new ArrayList<>();
    ArrayAdapter<String> adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_users_list);
        db = new DatabaseHelper(this);

        ListView lv = findViewById(R.id.lvUsers);
        adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, userList);
        lv.setAdapter(adapter);
        registerForContextMenu(lv);
        loadUsers();

        lv.setOnItemClickListener((p, v, pos, id) -> {
            Cursor c = db.getUserById(userIds.get(pos));
            if (c.moveToFirst()) {
                new AlertDialog.Builder(this)
                        .setTitle("User Details")
                        .setMessage(
                                "Name  : " + c.getString(1) + "\n" +
                                "Email : " + c.getString(2) + "\n" +
                                "Phone : " + c.getString(3))
                        .setPositiveButton("OK", null)
                        .show();
            }
            c.close();
        });
    }

    void loadUsers() {
        userList.clear(); userIds.clear();
        Cursor c = db.getAllUsers();
        while (c.moveToNext()) {
            userIds.add(c.getInt(0));
            userList.add(c.getString(1) + "  |  " + c.getString(2));
        }
        c.close();
        adapter.notifyDataSetChanged();
    }

    @Override
    public void onCreateContextMenu(ContextMenu menu, View v, ContextMenu.ContextMenuInfo info) {
        super.onCreateContextMenu(menu, v, info);
        menu.setHeaderTitle("Options");
        menu.add(0, 1, 0, "Edit");
        menu.add(0, 2, 0, "Delete");
    }

    @Override
    public boolean onContextItemSelected(MenuItem item) {
        AdapterView.AdapterContextMenuInfo info = (AdapterView.AdapterContextMenuInfo) item.getMenuInfo();
        int userId = userIds.get(info.position);
        if (item.getItemId() == 1) {
            // Edit
            EditText et = new EditText(this); et.setHint("New name");
            new AlertDialog.Builder(this).setTitle("Edit").setView(et)
                    .setPositiveButton("Save", (d, w) -> {
                        db.updateUser(userId, et.getText().toString(), "", "");
                        loadUsers();
                    }).setNegativeButton("Cancel", null).show();
        } else if (item.getItemId() == 2) {
            db.deleteUser(userId);
            loadUsers();
            Toast.makeText(this, "Deleted", Toast.LENGTH_SHORT).show();
        }
        return true;
    }
}
