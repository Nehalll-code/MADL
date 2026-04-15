package com.example.templates;

// ══════════════════════════════════════════════════════════════════════
// TEMPLATE T03: SPINNER — Simple + Spinner with Images
// ══════════════════════════════════════════════════════════════════════

import android.content.Context;
import android.os.Bundle;
import android.view.*;
import android.widget.*;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import java.util.Arrays;
import java.util.List;

public class SpinnerTemplates extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_spinner);

        // ═══════════════════════════════════════════
        // VARIANT A: Simple String Spinner
        // ═══════════════════════════════════════════
        Spinner spinnerSimple = findViewById(R.id.spinnerSimple);
        String[] options = {"Option 1", "Option 2", "Option 3", "Option 4"};

        ArrayAdapter<String> simpleAdapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                options
        );
        simpleAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerSimple.setAdapter(simpleAdapter);

        spinnerSimple.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                String selected = parent.getItemAtPosition(position).toString();
                Toast.makeText(SpinnerTemplates.this,
                        "Selected: " + selected, Toast.LENGTH_SHORT).show();
            }
            @Override
            public void onNothingSelected(AdapterView<?> parent) {}
        });

        // Get currently selected value programmatically:
        // String current = spinnerSimple.getSelectedItem().toString();
        // int pos = spinnerSimple.getSelectedItemPosition();

        // Reset spinner to first item:
        // spinnerSimple.setSelection(0);


        // ═══════════════════════════════════════════
        // VARIANT B: Spinner from XML string-array
        //   Define in res/values/strings.xml:
        //   <string-array name="cities">
        //       <item>Bangalore</item>
        //       <item>Mumbai</item>
        //   </string-array>
        // ═══════════════════════════════════════════
        // Spinner spinnerCities = findViewById(R.id.spinnerCities);
        // ArrayAdapter<CharSequence> cityAdapter = ArrayAdapter.createFromResource(
        //         this, R.array.cities, android.R.layout.simple_spinner_item);
        // cityAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        // spinnerCities.setAdapter(cityAdapter);


        // ═══════════════════════════════════════════
        // VARIANT C: Spinner with Icons (Custom Adapter)
        // ═══════════════════════════════════════════
        // See SpinnerItem class and CustomSpinnerAdapter class below
        Spinner spinnerWithIcons = findViewById(R.id.spinnerIcons);

        List<SpinnerItem> iconItems = Arrays.asList(
                new SpinnerItem("Car",   android.R.drawable.ic_menu_directions),
                new SpinnerItem("Bike",  android.R.drawable.ic_menu_mylocation),
                new SpinnerItem("Bus",   android.R.drawable.ic_menu_mapmode)
        );
        CustomSpinnerAdapter iconAdapter = new CustomSpinnerAdapter(this, iconItems);
        spinnerWithIcons.setAdapter(iconAdapter);

        spinnerWithIcons.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int pos, long id) {
                SpinnerItem item = (SpinnerItem) parent.getItemAtPosition(pos);
                Toast.makeText(SpinnerTemplates.this,
                        "Chosen: " + item.text, Toast.LENGTH_SHORT).show();
            }
            @Override
            public void onNothingSelected(AdapterView<?> parent) {}
        });
    }

    // ── Data class for icon spinner ──
    static class SpinnerItem {
        String text;
        int imageResId;
        SpinnerItem(String text, int imageResId) {
            this.text = text;
            this.imageResId = imageResId;
        }
    }

    // ── Custom Adapter ──
    static class CustomSpinnerAdapter extends ArrayAdapter<SpinnerItem> {
        public CustomSpinnerAdapter(Context context, List<SpinnerItem> items) {
            super(context, 0, items);
        }

        @NonNull @Override
        public View getView(int pos, @Nullable View convertView, @NonNull ViewGroup parent) {
            return buildView(pos, convertView, parent);
        }

        @Override
        public View getDropDownView(int pos, @Nullable View convertView, @NonNull ViewGroup parent) {
            return buildView(pos, convertView, parent);
        }

        private View buildView(int pos, View convertView, ViewGroup parent) {
            if (convertView == null)
                convertView = LayoutInflater.from(getContext())
                        .inflate(R.layout.item_spinner_icon, parent, false);
            SpinnerItem item = getItem(pos);
            ((ImageView) convertView.findViewById(R.id.ivSpinnerIcon))
                    .setImageResource(item.imageResId);
            ((TextView) convertView.findViewById(R.id.tvSpinnerText))
                    .setText(item.text);
            return convertView;
        }
    }
}
