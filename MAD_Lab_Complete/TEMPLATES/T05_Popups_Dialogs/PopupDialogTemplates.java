package com.example.templates;

// ══════════════════════════════════════════════════════════════════════
// TEMPLATE T05: ALL POPUPS / DIALOGS
// AlertDialog, Confirmation Dialog, Input Dialog,
// DatePickerDialog, TimePickerDialog, Custom Dialog
// ══════════════════════════════════════════════════════════════════════

import android.app.DatePickerDialog;
import android.app.TimePickerDialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.*;
import android.widget.*;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import java.util.Calendar;

public class PopupDialogTemplates extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_popups);

        // ═══════════════════════════════════════════
        // 1. Simple Alert Dialog (OK only)
        // ═══════════════════════════════════════════
        findViewById(R.id.btnAlert).setOnClickListener(v -> {
            new AlertDialog.Builder(this)
                    .setTitle("Alert!")
                    .setMessage("This is an alert dialog.")
                    .setPositiveButton("OK", (dialog, which) -> {
                        Toast.makeText(this, "OK clicked", Toast.LENGTH_SHORT).show();
                    })
                    .show();
        });

        // ═══════════════════════════════════════════
        // 2. Confirmation Dialog (Yes / No)
        // ═══════════════════════════════════════════
        findViewById(R.id.btnConfirm).setOnClickListener(v -> {
            new AlertDialog.Builder(this)
                    .setTitle("Confirm")
                    .setMessage("Are you sure you want to proceed?")
                    .setPositiveButton("Yes", (dialog, which) ->
                            Toast.makeText(this, "Confirmed!", Toast.LENGTH_SHORT).show())
                    .setNegativeButton("No", (dialog, which) ->
                            Toast.makeText(this, "Cancelled", Toast.LENGTH_SHORT).show())
                    .setNeutralButton("Maybe", null)
                    .setCancelable(false) // user must tap a button
                    .show();
        });

        // ═══════════════════════════════════════════
        // 3. Input Dialog (user types something)
        // ═══════════════════════════════════════════
        findViewById(R.id.btnInput).setOnClickListener(v -> {
            EditText input = new EditText(this);
            input.setHint("Type something here...");

            new AlertDialog.Builder(this)
                    .setTitle("Enter Details")
                    .setView(input)
                    .setPositiveButton("Submit", (dialog, which) -> {
                        String userInput = input.getText().toString();
                        Toast.makeText(this, "You entered: " + userInput, Toast.LENGTH_SHORT).show();
                    })
                    .setNegativeButton("Cancel", null)
                    .show();
        });

        // ═══════════════════════════════════════════
        // 4. List Dialog (choose from list)
        // ═══════════════════════════════════════════
        findViewById(R.id.btnList).setOnClickListener(v -> {
            String[] items = {"Cricket", "Football", "Badminton", "Tennis"};
            new AlertDialog.Builder(this)
                    .setTitle("Pick a Sport")
                    .setItems(items, (dialog, which) ->
                            Toast.makeText(this, "Chose: " + items[which], Toast.LENGTH_SHORT).show())
                    .show();
        });

        // ═══════════════════════════════════════════
        // 5. Single-Choice Radio Dialog
        // ═══════════════════════════════════════════
        final int[] selectedIdx = {0};
        String[] choices = {"Male", "Female", "Other"};
        findViewById(R.id.btnRadioList).setOnClickListener(v -> {
            new AlertDialog.Builder(this)
                    .setTitle("Select Gender")
                    .setSingleChoiceItems(choices, selectedIdx[0], (dialog, which) -> {
                        selectedIdx[0] = which;
                    })
                    .setPositiveButton("OK", (dialog, which) ->
                            Toast.makeText(this, "Selected: " + choices[selectedIdx[0]], Toast.LENGTH_SHORT).show())
                    .setNegativeButton("Cancel", null)
                    .show();
        });

        // ═══════════════════════════════════════════
        // 6. Multi-Choice Checkbox Dialog
        // ═══════════════════════════════════════════
        String[] toppings = {"Cheese", "Mushroom", "Onion", "Pepperoni"};
        boolean[] checked = {false, true, false, false};
        findViewById(R.id.btnMultiChoice).setOnClickListener(v -> {
            new AlertDialog.Builder(this)
                    .setTitle("Select Toppings")
                    .setMultiChoiceItems(toppings, checked, (dialog, which, isChecked) -> {
                        checked[which] = isChecked;
                    })
                    .setPositiveButton("Order", (dialog, which) -> {
                        StringBuilder sb = new StringBuilder("Ordered: ");
                        for (int i = 0; i < toppings.length; i++)
                            if (checked[i]) sb.append(toppings[i]).append(" ");
                        Toast.makeText(this, sb.toString(), Toast.LENGTH_LONG).show();
                    })
                    .setNegativeButton("Cancel", null)
                    .show();
        });

        // ═══════════════════════════════════════════
        // 7. DatePickerDialog
        // ═══════════════════════════════════════════
        Button btnDate = findViewById(R.id.btnDate);
        TextView tvDate = findViewById(R.id.tvDate);
        Calendar cal = Calendar.getInstance();

        btnDate.setOnClickListener(v -> {
            DatePickerDialog dpd = new DatePickerDialog(this,
                    (view, year, month, dayOfMonth) -> {
                        String date = dayOfMonth + "/" + (month + 1) + "/" + year;
                        tvDate.setText("Date: " + date);
                        Toast.makeText(this, "Selected: " + date, Toast.LENGTH_SHORT).show();
                    },
                    cal.get(Calendar.YEAR),
                    cal.get(Calendar.MONTH),
                    cal.get(Calendar.DAY_OF_MONTH)
            );
            // Optional: restrict past dates
            // dpd.getDatePicker().setMinDate(System.currentTimeMillis() - 1000);
            dpd.show();
        });

        // ═══════════════════════════════════════════
        // 8. TimePickerDialog
        // ═══════════════════════════════════════════
        Button btnTime = findViewById(R.id.btnTime);
        TextView tvTime = findViewById(R.id.tvTime);

        btnTime.setOnClickListener(v -> {
            TimePickerDialog tpd = new TimePickerDialog(this,
                    (view, hourOfDay, minute) -> {
                        String ampm = hourOfDay < 12 ? "AM" : "PM";
                        int hour12 = (hourOfDay % 12 == 0) ? 12 : hourOfDay % 12;
                        String time = String.format("%02d:%02d %s", hour12, minute, ampm);
                        tvTime.setText("Time: " + time);
                        Toast.makeText(this, "Selected: " + time, Toast.LENGTH_SHORT).show();
                    },
                    cal.get(Calendar.HOUR_OF_DAY),
                    cal.get(Calendar.MINUTE),
                    false  // false = 12-hr format, true = 24-hr
            );
            tpd.show();
        });

        // ═══════════════════════════════════════════
        // 9. Custom Dialog with XML layout
        //    (create res/layout/dialog_custom.xml first)
        // ═══════════════════════════════════════════
        findViewById(R.id.btnCustomDialog).setOnClickListener(v -> {
            View dialogView = LayoutInflater.from(this).inflate(R.layout.dialog_custom, null);
            EditText etDialogName = dialogView.findViewById(R.id.etDialogName);
            EditText etDialogEmail = dialogView.findViewById(R.id.etDialogEmail);

            AlertDialog dialog = new AlertDialog.Builder(this)
                    .setTitle("Register")
                    .setView(dialogView)
                    .setPositiveButton("Submit", null)  // null to prevent auto-dismiss
                    .setNegativeButton("Cancel", null)
                    .create();

            dialog.setOnShowListener(d -> {
                dialog.getButton(AlertDialog.BUTTON_POSITIVE).setOnClickListener(btn -> {
                    String name  = etDialogName.getText().toString();
                    String email = etDialogEmail.getText().toString();
                    if (name.isEmpty()) {
                        etDialogName.setError("Name required!");
                        return; // don't dismiss
                    }
                    Toast.makeText(this, "Registered: " + name, Toast.LENGTH_SHORT).show();
                    dialog.dismiss();
                });
            });
            dialog.show();
        });
    }
}
