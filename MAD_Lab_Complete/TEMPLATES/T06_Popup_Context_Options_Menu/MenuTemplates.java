package com.example.templates;

// ══════════════════════════════════════════════════════════════════════
// TEMPLATE T06: POPUP MENU + CONTEXT MENU (Long Press)
// ══════════════════════════════════════════════════════════════════════

import android.os.Bundle;
import android.view.*;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

public class MenuTemplates extends AppCompatActivity {

    ListView listView;
    String[] listItems = {"Item A", "Item B", "Item C", "Item D"};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_menus);

        // ═══════════════════════════════════════════
        // 1. POPUP MENU — anchored to a button
        // ═══════════════════════════════════════════
        Button btnPopup = findViewById(R.id.btnPopup);
        btnPopup.setOnClickListener(v -> {
            PopupMenu popup = new PopupMenu(this, v); // v = anchor view
            popup.getMenuInflater().inflate(R.menu.popup_menu, popup.getMenu());

            popup.setOnMenuItemClickListener(item -> {
                int id = item.getItemId();
                if (id == R.id.opt1) {
                    Toast.makeText(this, "Option 1 selected", Toast.LENGTH_SHORT).show();
                } else if (id == R.id.opt2) {
                    Toast.makeText(this, "Option 2 selected", Toast.LENGTH_SHORT).show();
                } else if (id == R.id.opt3) {
                    Toast.makeText(this, "Option 3 selected", Toast.LENGTH_SHORT).show();
                }
                return true;
            });
            popup.show();
        });

        // ═══════════════════════════════════════════
        // 2. CONTEXT MENU — long press on ListView
        // ═══════════════════════════════════════════
        listView = findViewById(R.id.lvItems);
        listView.setAdapter(new ArrayAdapter<>(this,
                android.R.layout.simple_list_item_1, listItems));

        // IMPORTANT: Register the view for context menu
        registerForContextMenu(listView);
    }

    // ── 2a. Create the context menu ──
    @Override
    public void onCreateContextMenu(ContextMenu menu, View v, ContextMenu.ContextMenuInfo menuInfo) {
        super.onCreateContextMenu(menu, v, menuInfo);
        menu.setHeaderTitle("Choose Action");
        menu.add(0, 1, 0, "Edit");
        menu.add(0, 2, 0, "Delete");
        menu.add(0, 3, 0, "Share");
        // Or inflate from XML: getMenuInflater().inflate(R.menu.context_menu, menu);
    }

    // ── 2b. Handle context menu item clicks ──
    @Override
    public boolean onContextItemSelected(MenuItem item) {
        AdapterView.AdapterContextMenuInfo info =
                (AdapterView.AdapterContextMenuInfo) item.getMenuInfo();
        String clickedItem = listItems[info.position];

        switch (item.getItemId()) {
            case 1: Toast.makeText(this, "Edit: " + clickedItem, Toast.LENGTH_SHORT).show(); return true;
            case 2: Toast.makeText(this, "Delete: " + clickedItem, Toast.LENGTH_SHORT).show(); return true;
            case 3: Toast.makeText(this, "Share: " + clickedItem, Toast.LENGTH_SHORT).show(); return true;
        }
        return super.onContextItemSelected(item);
    }

    // ═══════════════════════════════════════════
    // 3. OPTIONS MENU (Top App Bar / 3-dot menu)
    // ═══════════════════════════════════════════
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.options_menu, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        int id = item.getItemId();
        if (id == R.id.menuSearch) {
            Toast.makeText(this, "Search clicked", Toast.LENGTH_SHORT).show();
            return true;
        } else if (id == R.id.menuSettings) {
            Toast.makeText(this, "Settings clicked", Toast.LENGTH_SHORT).show();
            return true;
        } else if (id == R.id.menuAbout) {
            Toast.makeText(this, "About clicked", Toast.LENGTH_SHORT).show();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}
