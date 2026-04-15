package com.example.templates;

// ══════════════════════════════════════════════════════════════════════
// TEMPLATE T12: LISTVIEW — Simple, Custom Adapter, with DB data
// ══════════════════════════════════════════════════════════════════════

import android.content.Context;
import android.database.Cursor;
import android.os.Bundle;
import android.view.*;
import android.widget.*;
import androidx.appcompat.app.*;
import java.util.*;

public class ListViewTemplate extends AppCompatActivity {

    ListView listView;
    List<String>  itemList  = new ArrayList<>();
    List<Integer> itemIds   = new ArrayList<>();
    ArrayAdapter<String> adapter;
    DatabaseHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_listview);

        db = new DatabaseHelper(this);
        listView = findViewById(R.id.listView);

        // ═══════════════════════════════════════════
        // VARIANT A: Simple string list
        // ═══════════════════════════════════════════
        String[] sports = {"Cricket", "Football", "Tennis", "Badminton", "Hockey"};
        listView.setAdapter(new ArrayAdapter<>(this,
                android.R.layout.simple_list_item_1, sports));

        listView.setOnItemClickListener((parent, view, pos, id) ->
                Toast.makeText(this, "Clicked: " + sports[pos], Toast.LENGTH_SHORT).show());


        // ═══════════════════════════════════════════
        // VARIANT B: Load from SQLite into ListView
        // ═══════════════════════════════════════════
        adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, itemList);
        listView.setAdapter(adapter);
        loadFromDatabase();

        // Click → show details
        listView.setOnItemClickListener((parent, view, pos, id) -> {
            int userId = itemIds.get(pos);
            Cursor c = db.getUserById(userId);
            if (c.moveToFirst()) {
                String details = "Name:  " + c.getString(1) + "\n" +
                                 "Email: " + c.getString(2) + "\n" +
                                 "Phone: " + c.getString(3);
                new AlertDialog.Builder(this)
                        .setTitle("User Details")
                        .setMessage(details)
                        .setPositiveButton("OK", null)
                        .show();
            }
            c.close();
        });

        // Long press → Edit / Delete
        listView.setOnItemLongClickListener((parent, view, pos, id) -> {
            int userId = itemIds.get(pos);
            new AlertDialog.Builder(this)
                    .setTitle("Options")
                    .setItems(new String[]{"Edit", "Delete"}, (dialog, which) -> {
                        if (which == 0) editItem(userId);
                        else            deleteItem(userId, pos);
                    })
                    .show();
            return true;
        });

        // ═══════════════════════════════════════════
        // VARIANT C: Custom row layout adapter
        // ═══════════════════════════════════════════
        // listView.setAdapter(new CustomListAdapter(this, dataList));
    }

    private void loadFromDatabase() {
        itemList.clear();
        itemIds.clear();
        Cursor c = db.getAllUsers();
        while (c.moveToNext()) {
            itemIds.add(c.getInt(0));
            itemList.add(c.getString(1) + " — " + c.getString(2));
        }
        c.close();
        adapter.notifyDataSetChanged();
    }

    private void editItem(int userId) {
        EditText etName = new EditText(this);
        etName.setHint("New name");
        new AlertDialog.Builder(this)
                .setTitle("Edit Name")
                .setView(etName)
                .setPositiveButton("Save", (d, w) -> {
                    db.updateUser(userId, etName.getText().toString(), "", "");
                    loadFromDatabase();
                })
                .setNegativeButton("Cancel", null)
                .show();
    }

    private void deleteItem(int userId, int pos) {
        new AlertDialog.Builder(this)
                .setTitle("Delete?")
                .setMessage("Are you sure you want to delete this item?")
                .setPositiveButton("Delete", (d, w) -> {
                    db.deleteUser(userId);
                    loadFromDatabase();
                    Toast.makeText(this, "Deleted", Toast.LENGTH_SHORT).show();
                })
                .setNegativeButton("Cancel", null)
                .show();
    }


    // ═══════════════════════════════════════════
    // VARIANT C: Custom Adapter with name + subtitle
    // ═══════════════════════════════════════════
    static class CustomListAdapter extends BaseAdapter {
        Context ctx;
        List<String[]> data; // each item: [title, subtitle]

        CustomListAdapter(Context ctx, List<String[]> data) {
            this.ctx = ctx;
            this.data = data;
        }

        @Override public int getCount() { return data.size(); }
        @Override public Object getItem(int pos) { return data.get(pos); }
        @Override public long getItemId(int pos) { return pos; }

        @Override
        public View getView(int pos, View convertView, ViewGroup parent) {
            if (convertView == null)
                convertView = LayoutInflater.from(ctx)
                        .inflate(R.layout.item_custom_row, parent, false);
            String[] item = data.get(pos);
            ((TextView) convertView.findViewById(R.id.tvTitle)).setText(item[0]);
            ((TextView) convertView.findViewById(R.id.tvSubtitle)).setText(item[1]);
            return convertView;
        }
    }
}
