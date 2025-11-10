package com.example.contactdatabase;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.util.Log;
import java.util.ArrayList;
import java.util.List;

public class DatabaseHelper extends SQLiteOpenHelper {
    private static final int DATABASE_VERSION = 2;
    private static final String DATABASE_NAME = "contact_db";

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String CREATE_TABLE = "CREATE TABLE people (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "name TEXT, " +
                "dob TEXT, " +
                "email TEXT, " +
                "avatar_id INTEGER)";
        db.execSQL(CREATE_TABLE);
        Log.d("DBHelper", "Database created successfully");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS people");
        onCreate(db);
    }

    public long addPerson(Person p) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("name", p.getName());
        values.put("dob", p.getBirthDate());
        values.put("email", p.getEmail());
        values.put("avatar_id", p.getAvatarResourceId());

        long id = db.insert("people", null, values);
        db.close();
        return id;
    }

    public List<Person> getAllPeople() {
        List<Person> list = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        // Select All Query
        String selectQuery = "SELECT * FROM people";
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor.moveToFirst()) {
            do {
                int id = cursor.getInt(cursor.getColumnIndexOrThrow("id"));
                String name = cursor.getString(cursor.getColumnIndexOrThrow("name"));
                String dob = cursor.getString(cursor.getColumnIndexOrThrow("dob"));
                String email = cursor.getString(cursor.getColumnIndexOrThrow("email"));
                int avatarId = cursor.getInt(cursor.getColumnIndexOrThrow("avatar_id"));

                list.add(new Person(id, name, dob, email, avatarId));
            } while (cursor.moveToNext());
        }
        cursor.close();
        db.close();
        return list;
    }
}