package com.example.toolrentalsystem.database;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DatabaseHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "ToolsRental.db";
    private static final int DATABASE_VERSION = 1;

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {

        // USERS TABLE
        db.execSQL("CREATE TABLE users (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "email TEXT UNIQUE," +
                "password TEXT)");

        // EQUIPMENT TABLE
        db.execSQL("CREATE TABLE equipment (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "name TEXT," +
                "price REAL," +
                "quantity INTEGER)");

        // RENTALS TABLE
        db.execSQL("CREATE TABLE rentals (" +
                "rental_id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "user_email TEXT," +
                "equipment_id INTEGER," +
                "status TEXT)");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS users");
        db.execSQL("DROP TABLE IF EXISTS equipment");
        db.execSQL("DROP TABLE IF EXISTS rentals");
        onCreate(db);
    }

    // =========================
    // USER METHODS
    // =========================

    public boolean insertUser(String email, String password) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("email", email);
        values.put("password", password);

        long result = db.insert("users", null, values);
        return result != -1;
    }

    public boolean checkUser(String email, String password) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery(
                "SELECT * FROM users WHERE email=? AND password=?",
                new String[]{email, password});

        boolean exists = cursor.getCount() > 0;
        cursor.close();   // Important
        return exists;
    }

    public Cursor getAllUsers() {
        SQLiteDatabase db = this.getReadableDatabase();
        return db.rawQuery("SELECT * FROM users", null);
    }

    public boolean deleteUser(int id) {
        SQLiteDatabase db = this.getWritableDatabase();
        return db.delete("users", "id=?", new String[]{String.valueOf(id)}) > 0;
    }

    // =========================
    // EQUIPMENT METHODS
    // =========================

    public boolean insertEquipment(String name, double price, int quantity) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("name", name);
        values.put("price", price);
        values.put("quantity", quantity);

        long result = db.insert("equipment", null, values);
        return result != -1;
    }

    public Cursor getAllEquipment() {
        SQLiteDatabase db = this.getReadableDatabase();
        return db.rawQuery("SELECT * FROM equipment", null);
    }

    // =========================
    // RENTAL METHODS
    // =========================

    public boolean rentEquipment(String userEmail, int equipmentId) {
        SQLiteDatabase db = this.getWritableDatabase();

        Cursor cursor = db.rawQuery(
                "SELECT quantity FROM equipment WHERE id=?",
                new String[]{String.valueOf(equipmentId)});

        if (cursor.moveToFirst()) {
            int quantity = cursor.getInt(0);

            if (quantity > 0) {

                // Reduce quantity
                ContentValues updateValues = new ContentValues();
                updateValues.put("quantity", quantity - 1);

                db.update("equipment",
                        updateValues,
                        "id=?",
                        new String[]{String.valueOf(equipmentId)});

                // Insert rental record
                ContentValues rentalValues = new ContentValues();
                rentalValues.put("user_email", userEmail);
                rentalValues.put("equipment_id", equipmentId);
                rentalValues.put("status", "RENTED");

                db.insert("rentals", null, rentalValues);

                cursor.close();
                return true;
            }
        }

        cursor.close();
        return false;
    }

    public boolean returnEquipment(int equipmentId) {
        SQLiteDatabase db = this.getWritableDatabase();

        Cursor cursor = db.rawQuery(
                "SELECT quantity FROM equipment WHERE id=?",
                new String[]{String.valueOf(equipmentId)});

        if (cursor.moveToFirst()) {
            int quantity = cursor.getInt(0);

            ContentValues values = new ContentValues();
            values.put("quantity", quantity + 1);

            db.update("equipment",
                    values,
                    "id=?",
                    new String[]{String.valueOf(equipmentId)});

            cursor.close();
            return true;
        }

        cursor.close();
        return false;
    }
}
