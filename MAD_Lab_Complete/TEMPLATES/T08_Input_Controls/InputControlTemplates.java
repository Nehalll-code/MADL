package com.example.templates;

// ══════════════════════════════════════════════════════════════════════
// TEMPLATE T08: ALL INPUT CONTROLS
// EditText, CheckBox, RadioButton, ToggleButton, Switch, RatingBar
// ══════════════════════════════════════════════════════════════════════

import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

public class InputControlTemplates extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_inputs);

        // ═══════════════════════════════════════════
        // 1. EditText — reading all input types
        // ═══════════════════════════════════════════
        EditText etName    = findViewById(R.id.etName);
        EditText etEmail   = findViewById(R.id.etEmail);
        EditText etPhone   = findViewById(R.id.etPhone);
        EditText etPass    = findViewById(R.id.etPassword);
        EditText etNumber  = findViewById(R.id.etNumber);

        // Validate empty
        String name = etName.getText().toString().trim();
        if (name.isEmpty()) {
            etName.setError("Name is required!");
            etName.requestFocus();
        }
        // Validate email
        String email = etEmail.getText().toString().trim();
        if (!android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            etEmail.setError("Enter valid email!");
        }
        // Validate phone (10 digits)
        String phone = etPhone.getText().toString().trim();
        if (phone.length() != 10) {
            etPhone.setError("Enter 10-digit phone!");
        }


        // ═══════════════════════════════════════════
        // 2. CheckBox — single + multiple
        // ═══════════════════════════════════════════
        CheckBox cbAgree   = findViewById(R.id.cbAgree);
        CheckBox cbNewsLetter = findViewById(R.id.cbNewsletter);

        cbAgree.setOnCheckedChangeListener((btn, isChecked) ->
                Toast.makeText(this,
                        isChecked ? "Terms accepted" : "Terms declined",
                        Toast.LENGTH_SHORT).show());

        // Read state:
        // boolean agreed = cbAgree.isChecked();


        // ═══════════════════════════════════════════
        // 3. RadioButton + RadioGroup (single selection)
        // ═══════════════════════════════════════════
        RadioGroup rgGender = findViewById(R.id.rgGender);

        rgGender.setOnCheckedChangeListener((group, checkedId) -> {
            if (checkedId == R.id.rbMale)   Toast.makeText(this, "Male selected", Toast.LENGTH_SHORT).show();
            if (checkedId == R.id.rbFemale) Toast.makeText(this, "Female selected", Toast.LENGTH_SHORT).show();
            if (checkedId == R.id.rbOther)  Toast.makeText(this, "Other selected", Toast.LENGTH_SHORT).show();
        });

        // Get selected radio button text:
        // int selectedId = rgGender.getCheckedRadioButtonId();
        // RadioButton rb = findViewById(selectedId);
        // String selectedText = rb.getText().toString();


        // ═══════════════════════════════════════════
        // 4. ToggleButton
        // ═══════════════════════════════════════════
        ToggleButton toggleBtn = findViewById(R.id.toggleBtn);
        toggleBtn.setOnCheckedChangeListener((btn, isChecked) ->
                Toast.makeText(this, isChecked ? "ON" : "OFF", Toast.LENGTH_SHORT).show());

        // Programmatically set:
        // toggleBtn.setChecked(true);
        // boolean state = toggleBtn.isChecked();


        // ═══════════════════════════════════════════
        // 5. Switch (modern ON/OFF)
        // ═══════════════════════════════════════════
        Switch switchDark = findViewById(R.id.switchDarkMode);
        switchDark.setOnCheckedChangeListener((btn, isChecked) ->
                Toast.makeText(this, "Dark Mode: " + (isChecked ? "ON" : "OFF"), Toast.LENGTH_SHORT).show());


        // ═══════════════════════════════════════════
        // 6. RatingBar (star rating)
        // ═══════════════════════════════════════════
        RatingBar ratingBar = findViewById(R.id.ratingBar);
        TextView tvRatingResult = findViewById(R.id.tvRatingResult);

        ratingBar.setOnRatingBarChangeListener((bar, rating, fromUser) ->
                tvRatingResult.setText("Rating: " + rating + " / 5"));

        // Get rating value:
        // float stars = ratingBar.getRating(); // e.g. 3.5


        // ═══════════════════════════════════════════
        // 7. SUBMIT BUTTON — collect all values
        // ═══════════════════════════════════════════
        Button btnSubmit = findViewById(R.id.btnSubmit);
        btnSubmit.setOnClickListener(v -> {
            String n = etName.getText().toString().trim();
            String e = etEmail.getText().toString().trim();

            // Validate
            if (n.isEmpty()) { etName.setError("Required!"); return; }
            if (e.isEmpty()) { etEmail.setError("Required!"); return; }

            // Get RadioButton selection
            int selId = rgGender.getCheckedRadioButtonId();
            String gender = selId == -1 ? "Not selected" :
                    ((RadioButton) findViewById(selId)).getText().toString();

            // Collect checkboxes
            StringBuilder extras = new StringBuilder();
            if (cbAgree.isChecked())      extras.append("Terms Agreed ");
            if (cbNewsLetter.isChecked()) extras.append("Newsletter ");

            float stars = ratingBar.getRating();

            String summary = "Name: " + n + "\nEmail: " + e +
                    "\nGender: " + gender + "\nRating: " + stars +
                    "\nExtras: " + extras;

            Toast.makeText(this, summary, Toast.LENGTH_LONG).show();
        });
    }
}
