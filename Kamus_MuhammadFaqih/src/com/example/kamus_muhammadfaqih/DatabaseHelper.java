package com.example.kamus_muhammadfaqih;

import android.content.ContentValues;
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.widget.Toast;

public class DatabaseHelper extends SQLiteOpenHelper {
    private static final String DATABASE_NAME = "dbkamus";
    public static final String INGGRIS = "inggris";
    public static final String INDONESIA = "indonesia";
    public static final String JERMAN = "jerman"; // ubah ke huruf kecil biar konsisten
    private Context context; // tambahkan context untuk Toast

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, 1);
        this.context = context; // simpan context
    }

    // method createTable untuk membuat table kamus
    public void createTable(SQLiteDatabase db) {
        db.execSQL("DROP TABLE IF EXISTS kamus");
        db.execSQL("CREATE TABLE IF NOT EXISTS kamus (_id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "inggris TEXT, indonesia TEXT, jerman TEXT);");
    }

    public void generateData(SQLiteDatabase db) {
        ContentValues cv = new ContentValues();

        cv.put(INGGRIS, "run");
        cv.put(INDONESIA, "lari");
        cv.put(JERMAN, "laufen");
        db.insert("kamus", null, cv); // nullColumnHack diganti null

        cv.clear();
        cv.put(INGGRIS, "walk");
        cv.put(INDONESIA, "jalan");
        cv.put(JERMAN, "gehen");
        db.insert("kamus", null, cv);

        cv.clear();
        cv.put(INGGRIS, "read");
        cv.put(INDONESIA, "membaca");
        cv.put(JERMAN, "lesen");
        db.insert("kamus", null, cv);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        // TODO Auto-generated method stub
        createTable(db);
        generateData(db);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        // TODO Auto-generated method stub
        Toast.makeText(context, "OnCreate dipanggil", Toast.LENGTH_SHORT).show();
        createTable(db);
        generateData(db);
    }
}
