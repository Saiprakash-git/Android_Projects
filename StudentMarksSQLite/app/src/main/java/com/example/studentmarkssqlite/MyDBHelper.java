package com.example.studentmarkssqlite;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.util.Log;

public class MyDBHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "StudentDatabase";
    private static final int DATABASE_VERSION = 1;

    public MyDBHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        // Create the student table
        db.execSQL("CREATE TABLE IF NOT EXISTS student ("
                + "name TEXT,"
                + "roll_no TEXT UNIQUE,"
                + "cgpa REAL);");

        Log.d("MyDBHelper", "Table 'student' created successfully");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        // Drop the student table if it exists and create a new one
        db.execSQL("DROP TABLE IF EXISTS student");
        onCreate(db);
    }
}
