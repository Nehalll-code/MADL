package com.example.templates;

// ══════════════════════════════════════════════════════════════════════
// TEMPLATE T09: SQLite — Complete CRUD
// Copy DatabaseHelper and adapt table/column names for your project
// ══════════════════════════════════════════════════════════════════════

import android.content.*;
import android.database.*;
import android.database.sqlite.*;

public class DatabaseHelper extends SQLiteOpenHelper {

    // ── Change these to match your project ──
    private static final String DATABASE_NAME    = "MyApp.db";
    private static final int    DATABASE_VERSION = 1;

    // Table name and columns — CHANGE THESE
    public static final String TABLE_USERS    = "users";
    public static final String COL_ID         = "id";
    public static final String COL_NAME       = "name";
    public static final String COL_EMAIL      = "email";
    public static final String COL_PHONE      = "phone";
    public static final String COL_PASSWORD   = "password";
    public static final String COL_CREATED_AT = "created_at";

    private static final String CREATE_TABLE_USERS =
            "CREATE TABLE " + TABLE_USERS + " (" +
            COL_ID       + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
            COL_NAME     + " TEXT NOT NULL, " +
            COL_EMAIL    + " TEXT UNIQUE, " +
            COL_PHONE    + " TEXT, " +
            COL_PASSWORD + " TEXT, " +
            COL_CREATED_AT + " TEXT" +
            ")";

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL(CREATE_TABLE_USERS);
        // Add more tables here if needed:
        // db.execSQL(CREATE_TABLE_ORDERS);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_USERS);
        onCreate(db);
    }

    // ══════════════════════════════════════════════════════════════════
    // CREATE — Insert a new record
    // ══════════════════════════════════════════════════════════════════
    public long insertUser(String name, String email, String phone, String password) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put(COL_NAME,     name);
        cv.put(COL_EMAIL,    email);
        cv.put(COL_PHONE,    phone);
        cv.put(COL_PASSWORD, password);
        cv.put(COL_CREATED_AT, new java.util.Date().toString());
        long id = db.insert(TABLE_USERS, null, cv);
        db.close();
        return id; // returns -1 if failed, positive row ID if success
    }

    // ══════════════════════════════════════════════════════════════════
    // READ — Get all records as Cursor
    // ══════════════════════════════════════════════════════════════════
    public Cursor getAllUsers() {
        SQLiteDatabase db = this.getReadableDatabase();
        return db.rawQuery("SELECT * FROM " + TABLE_USERS, null);
        // Caller must call cursor.close() after use!
    }

    // READ — Get single record by ID
    public Cursor getUserById(int id) {
        SQLiteDatabase db = this.getReadableDatabase();
        return db.rawQuery(
                "SELECT * FROM " + TABLE_USERS + " WHERE " + COL_ID + " = ?",
                new String[]{String.valueOf(id)});
    }

    // READ — Get record by email (for login)
    public Cursor getUserByEmail(String email) {
        SQLiteDatabase db = this.getReadableDatabase();
        return db.rawQuery(
                "SELECT * FROM " + TABLE_USERS + " WHERE " + COL_EMAIL + " = ?",
                new String[]{email});
    }

    // READ — Search by name
    public Cursor searchUsers(String query) {
        SQLiteDatabase db = this.getReadableDatabase();
        return db.rawQuery(
                "SELECT * FROM " + TABLE_USERS + " WHERE " + COL_NAME + " LIKE ?",
                new String[]{"%" + query + "%"});
    }

    // READ — Count records
    public int getUserCount() {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor c = db.rawQuery("SELECT COUNT(*) FROM " + TABLE_USERS, null);
        c.moveToFirst();
        int count = c.getInt(0);
        c.close();
        return count;
    }

    // ══════════════════════════════════════════════════════════════════
    // UPDATE — Modify an existing record
    // ══════════════════════════════════════════════════════════════════
    public int updateUser(int id, String name, String email, String phone) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put(COL_NAME,  name);
        cv.put(COL_EMAIL, email);
        cv.put(COL_PHONE, phone);
        int rows = db.update(TABLE_USERS, cv,
                COL_ID + " = ?", new String[]{String.valueOf(id)});
        db.close();
        return rows; // number of rows updated
    }

    // ══════════════════════════════════════════════════════════════════
    // DELETE — Remove a record
    // ══════════════════════════════════════════════════════════════════
    public int deleteUser(int id) {
        SQLiteDatabase db = this.getWritableDatabase();
        int rows = db.delete(TABLE_USERS,
                COL_ID + " = ?", new String[]{String.valueOf(id)});
        db.close();
        return rows;
    }

    public void deleteAllUsers() {
        SQLiteDatabase db = this.getWritableDatabase();
        db.execSQL("DELETE FROM " + TABLE_USERS);
        db.close();
    }

    // ══════════════════════════════════════════════════════════════════
    // LOGIN CHECK — verify email + password
    // ══════════════════════════════════════════════════════════════════
    public boolean checkLogin(String email, String password) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor c = db.rawQuery(
                "SELECT * FROM " + TABLE_USERS +
                " WHERE " + COL_EMAIL + " = ? AND " + COL_PASSWORD + " = ?",
                new String[]{email, password});
        boolean exists = c.getCount() > 0;
        c.close();
        return exists;
    }

    // ══════════════════════════════════════════════════════════════════
    // EXAMPLE USAGE IN ACTIVITY:
    //
    // DatabaseHelper db = new DatabaseHelper(this);
    //
    // // INSERT
    // long id = db.insertUser("Nehal", "nehal@mit.edu", "9876543210", "pass123");
    // if (id > 0) Toast.makeText(this, "Registered!", Toast.LENGTH_SHORT).show();
    //
    // // READ ALL
    // Cursor c = db.getAllUsers();
    // while (c.moveToNext()) {
    //     String name  = c.getString(c.getColumnIndexOrThrow("name"));
    //     String email = c.getString(c.getColumnIndexOrThrow("email"));
    //     // use name and email
    // }
    // c.close();
    //
    // // LOGIN
    // if (db.checkLogin(email, pass)) { // go to home }
    // else { Toast "Invalid credentials" }
    //
    // // UPDATE
    // db.updateUser(userId, newName, newEmail, newPhone);
    //
    // // DELETE
    // db.deleteUser(userId);
    // ══════════════════════════════════════════════════════════════════
}
