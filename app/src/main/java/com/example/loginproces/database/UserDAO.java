package com.example.loginproces.database;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.example.loginproces.models.User;

public class UserDAO {
    private SQLiteDatabase database;
    private DatabaseHelper dbHelper;

    public UserDAO(Context context) {
        dbHelper = new DatabaseHelper(context);
    }

    public void open() {
        try {
            database = dbHelper.getWritableDatabase();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void close() {
        try {
            dbHelper.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public long insertUser(User user) {
        long id = -1;
        try {
            open();
            ContentValues values = new ContentValues();
            values.put(DatabaseHelper.COLUMN_NOM, user.getNom());
            values.put(DatabaseHelper.COLUMN_AGE, user.getAge());
            values.put(DatabaseHelper.COLUMN_EMAIL, user.getEmail());
            values.put(DatabaseHelper.COLUMN_PASSWORD, user.getPassword());

            id = database.insert(DatabaseHelper.TABLE_USER, null, values);
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            close();
        }
        return id;
    }

    public User checkUser(String email, String password) {
        User user = null;
        try {
            open();
            String query = "SELECT * FROM " + DatabaseHelper.TABLE_USER + 
                          " WHERE " + DatabaseHelper.COLUMN_EMAIL + " = ? AND " +
                          DatabaseHelper.COLUMN_PASSWORD + " = ?";
            
            Cursor cursor = database.rawQuery(query, new String[]{email, password});
            
            if (cursor.moveToFirst()) {
                user = new User();
                user.setId(cursor.getInt(cursor.getColumnIndexOrThrow(DatabaseHelper.COLUMN_ID)));
                user.setNom(cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.COLUMN_NOM)));
                user.setAge(cursor.getInt(cursor.getColumnIndexOrThrow(DatabaseHelper.COLUMN_AGE)));
                user.setEmail(cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.COLUMN_EMAIL)));
                user.setPassword(cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.COLUMN_PASSWORD)));
            }
            cursor.close();
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            close();
        }
        return user;
    }
}
