// ══════════════════════════════════════════════════════════════════════
// MAD LAB — QUICK REFERENCE CHEAT SHEET
// All common Android snippets. Ctrl+F to find what you need.
// ══════════════════════════════════════════════════════════════════════

// ─── NAVIGATE TO ANOTHER ACTIVITY ───
Intent i = new Intent(this, TargetActivity.class);
i.putExtra("key", "value");   // optional data
startActivity(i);

// ─── RECEIVE DATA IN NEXT ACTIVITY ───
String val = getIntent().getStringExtra("key");
int num     = getIntent().getIntExtra("key", 0);
boolean b   = getIntent().getBooleanExtra("key", false);

// ─── GO BACK (like Back button) ───
finish();

// ─── TOAST ───
Toast.makeText(this, "Message", Toast.LENGTH_SHORT).show();
Toast.makeText(this, "Long msg", Toast.LENGTH_LONG).show();

// ─── FIND VIEWS ───
TextView tv     = findViewById(R.id.tvName);
EditText et     = findViewById(R.id.etInput);
Button btn      = findViewById(R.id.btnSubmit);
CheckBox cb     = findViewById(R.id.cbAgree);
RadioGroup rg   = findViewById(R.id.radioGroup);
Spinner sp      = findViewById(R.id.spinner);
SeekBar sb      = findViewById(R.id.seekBar);
ListView lv     = findViewById(R.id.listView);
ImageView iv    = findViewById(R.id.imageView);
ToggleButton tb = findViewById(R.id.toggleButton);
Switch sw       = findViewById(R.id.switchMode);
RatingBar rb    = findViewById(R.id.ratingBar);

// ─── EDITTEXT ───
String val = et.getText().toString().trim();
et.setText("New value");
et.setError("Required!");
if (val.isEmpty()) { et.setError("Required!"); return; }

// ─── CHECKBOX ───
boolean isChecked = cb.isChecked();
cb.setChecked(true);
cb.setEnabled(false);  // lock it
cb.setOnCheckedChangeListener((btn, checked) -> { });

// ─── RADIOGROUP ───
int id = rg.getCheckedRadioButtonId();
String selected = id == -1 ? "None" : ((RadioButton) findViewById(id)).getText().toString();
rg.clearCheck();  // deselect all

// ─── SPINNER ───
String[] options = {"A","B","C"};
sp.setAdapter(new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, options));
String chosen = sp.getSelectedItem().toString();
int pos = sp.getSelectedItemPosition();
sp.setSelection(0);  // reset
sp.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
    @Override public void onItemSelected(AdapterView<?> p, View v, int pos, long id) { }
    @Override public void onNothingSelected(AdapterView<?> p) { }
});

// ─── SEEKBAR ───
sb.setMax(100);
sb.setProgress(50);
int val2 = sb.getProgress();
sb.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
    @Override public void onProgressChanged(SeekBar s, int p, boolean f) { }
    @Override public void onStartTrackingTouch(SeekBar s) { }
    @Override public void onStopTrackingTouch(SeekBar s) { }
});

// ─── TOGGLEBUTTON ───
boolean on = tb.isChecked();
tb.setChecked(true);
tb.setOnCheckedChangeListener((btn, isOn) -> { });

// ─── SWITCH ───
boolean on2 = sw.isChecked();
sw.setOnCheckedChangeListener((btn, isOn) -> { });

// ─── RATINGBAR ───
float stars = rb.getRating();
rb.setRating(3.5f);
rb.setOnRatingBarChangeListener((bar, rating, fromUser) -> { });

// ─── IMAGEVIEW ───
iv.setImageResource(R.drawable.image_name);
iv.setImageResource(android.R.drawable.ic_menu_camera); // system icon
iv.setOnClickListener(v -> { });

// ─── DATE PICKER ───
Calendar cal = Calendar.getInstance();
new DatePickerDialog(this, (view, year, month, day) -> {
    String date = day + "/" + (month+1) + "/" + year;
}, cal.get(Calendar.YEAR), cal.get(Calendar.MONTH), cal.get(Calendar.DAY_OF_MONTH)).show();

// ─── TIME PICKER ───
new TimePickerDialog(this, (view, hour, min) -> {
    String time = String.format("%02d:%02d %s", hour%12==0?12:hour%12, min, hour<12?"AM":"PM");
}, cal.get(Calendar.HOUR_OF_DAY), cal.get(Calendar.MINUTE), false).show();

// ─── ALERT DIALOG ───
new AlertDialog.Builder(this)
    .setTitle("Title").setMessage("Message")
    .setPositiveButton("OK", (d,w) -> { })
    .setNegativeButton("Cancel", null)
    .show();

// ─── CONFIRM DIALOG ───
new AlertDialog.Builder(this)
    .setTitle("Confirm").setMessage("Are you sure?")
    .setPositiveButton("Yes", (d,w) -> { /* do action */ })
    .setNegativeButton("No", null).show();

// ─── INPUT DIALOG ───
EditText et2 = new EditText(this); et2.setHint("Enter...");
new AlertDialog.Builder(this).setTitle("Input").setView(et2)
    .setPositiveButton("OK", (d,w) -> { String val3 = et2.getText().toString(); })
    .setNegativeButton("Cancel", null).show();

// ─── POPUP MENU ───
PopupMenu popup = new PopupMenu(this, anchorView);
popup.getMenuInflater().inflate(R.menu.popup_menu, popup.getMenu());
popup.setOnMenuItemClickListener(item -> {
    if (item.getItemId() == R.id.option1) { }
    return true;
});
popup.show();

// ─── CONTEXT MENU (long press list) ───
registerForContextMenu(listView);
// Override:
// onCreateContextMenu(menu, v, info) → menu.add(0, id, 0, "Title");
// onContextItemSelected(item)        → handle click

// ─── OPTIONS MENU (3-dot / top bar) ───
// Override onCreateOptionsMenu: inflater.inflate(R.menu.options_menu, menu)
// Override onOptionsItemSelected:  item.getItemId() == R.id.menuItem

// ─── LISTVIEW ───
String[] data = {"A","B","C"};
lv.setAdapter(new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, data));
lv.setOnItemClickListener((parent, view, pos, id) -> { String s = data[pos]; });
lv.setOnItemLongClickListener((p,v,pos,id) -> { /* show options */ return true; });

// ─── LISTVIEW FROM DB (with notifyDataSetChanged) ───
List<String> list = new ArrayList<>();
ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, list);
lv.setAdapter(adapter);
// After DB change:
list.clear(); // re-populate list; adapter.notifyDataSetChanged();

// ─── SQLITE — OPEN / CREATE ───
SQLiteDatabase db = openOrCreateDatabase("app.db", MODE_PRIVATE, null);
db.execSQL("CREATE TABLE IF NOT EXISTS users(id INTEGER PRIMARY KEY AUTOINCREMENT, name TEXT, email TEXT)");

// ─── SQLITE — INSERT ───
ContentValues cv = new ContentValues();
cv.put("name", "Alice"); cv.put("email", "alice@x.com");
long rowId = db.insert("users", null, cv);

// ─── SQLITE — QUERY ALL ───
Cursor c = db.rawQuery("SELECT * FROM users", null);
while (c.moveToNext()) {
    int id = c.getInt(0); String name = c.getString(1); String email = c.getString(2);
}
c.close();

// ─── SQLITE — QUERY BY CONDITION ───
Cursor c2 = db.rawQuery("SELECT * FROM users WHERE email=?", new String[]{"alice@x.com"});

// ─── SQLITE — UPDATE ───
ContentValues cv2 = new ContentValues(); cv2.put("name", "Bob");
db.update("users", cv2, "id=?", new String[]{"1"});

// ─── SQLITE — DELETE ───
db.delete("users", "id=?", new String[]{"1"});

// ─── SHARED PREFERENCES — SAVE ───
SharedPreferences prefs = getSharedPreferences("MyPrefs", MODE_PRIVATE);
prefs.edit().putString("name","Alice").putBoolean("loggedIn",true).putInt("score",100).apply();

// ─── SHARED PREFERENCES — READ ───
String name2 = prefs.getString("name", "default");
boolean loggedIn = prefs.getBoolean("loggedIn", false);
int score = prefs.getInt("score", 0);

// ─── SHARED PREFERENCES — CLEAR (logout) ───
prefs.edit().clear().apply();

// ─── VALIDATION PATTERNS ───
// Email:
boolean validEmail = android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches();
// Phone (10 digits):
boolean validPhone = phone.matches("[0-9]{10}");
// Not empty:
if (name.isEmpty()) { etName.setError("Required!"); return; }
// Password min 6 chars:
if (pass.length() < 6) { etPass.setError("Min 6 characters!"); return; }

// ─── REGISTER ALL ACTIVITIES IN MANIFEST ───
// In AndroidManifest.xml, inside <application>:
// <activity android:name=".ActivityName"/>

// ─── DISABLE BACK BUTTON ───
@Override public void onBackPressed() { /* do nothing or show dialog */ }

// ─── FINISH AND CLEAR BACK STACK (e.g. after login) ───
Intent i2 = new Intent(this, HomeActivity.class);
i2.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
startActivity(i2);
