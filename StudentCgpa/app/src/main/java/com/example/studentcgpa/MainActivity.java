package com.example.studentcgpa;
import android.annotation.SuppressLint;
import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    public MyDBHelper dbHelper;
    public EditText editTextName, editTextRollNo, editTextCGPA;
    public TextView tvResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        dbHelper = new MyDBHelper(this);
        editTextName = findViewById(R.id.editTextName);
        editTextRollNo = findViewById(R.id.editTextRollNo);
        editTextCGPA = findViewById(R.id.editTextCGPA);
        tvResult = findViewById(R.id.tvResult);
    }

    // Insert student into the database
    public void insertStudent(View view) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();

        String name = editTextName.getText().toString().trim();
        String rollNo = editTextRollNo.getText().toString().trim();
        String cgpaStr = editTextCGPA.getText().toString().trim();

        if (name.isEmpty() || rollNo.isEmpty() || cgpaStr.isEmpty()) {
            Toast.makeText(this, "Please enter all fields", Toast.LENGTH_SHORT).show();
            return;
        }
        double cgpa = -1;
        try {
            cgpa = Double.parseDouble(cgpaStr);
        } catch (Exception e) {
            Toast.makeText(this, "Please enter Valid cgpa", Toast.LENGTH_SHORT).show();
        }

        ContentValues values = new ContentValues();
        values.put("name", name);
        values.put("roll_no", rollNo);
        values.put("cgpa", cgpa);

        try {
            long newRowId=-1;
            if(cgpa!=-1){
                newRowId = db.insertOrThrow("student", null, values);
            }
            if (newRowId != -1) {
                Toast.makeText(this, "Student inserted successfully", Toast.LENGTH_SHORT).show();
                clearInputFields();
            } else {
                Toast.makeText(this, "Failed to insert student", Toast.LENGTH_SHORT).show();
            }
        } catch (Exception e) {
            Toast.makeText(this, " Roll number must be unique" , Toast.LENGTH_SHORT).show();
        }
    }

    // Update student in the database
    public void updateStudent(View view) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        String name = editTextName.getText().toString().trim();
        String rollNo = editTextRollNo.getText().toString().trim();
        String cgpaStr = editTextCGPA.getText().toString().trim();

        if (name.isEmpty()||rollNo.isEmpty() || cgpaStr.isEmpty()) {
            Toast.makeText(this, "Please enter All the details", Toast.LENGTH_SHORT).show();
            return;
        }

        double cgpa = Double.parseDouble(cgpaStr);

        ContentValues values = new ContentValues();
        values.put("name", name);
        values.put("cgpa", cgpa);

        try {
            int rowsAffected = db.update("student", values, "roll_no=?", new String[]{rollNo});

            if (rowsAffected > 0) {
                Toast.makeText(this, rowsAffected + " student(s) updated", Toast.LENGTH_SHORT).show();
                clearInputFields();
            } else {
                Toast.makeText(this, "No student updated", Toast.LENGTH_SHORT).show();
            }
        } catch (Exception e) {
            Toast.makeText(this, "Error: " + e.getMessage(), Toast.LENGTH_SHORT).show();
        }
    }

    // Delete student from the database
    public void deleteStudent(View view) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();

        String rollNo = editTextRollNo.getText().toString().trim();

        if (rollNo.isEmpty()) {
            Toast.makeText(this, "Please enter Roll No", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            int rowsAffected = db.delete("student", "roll_no=?", new String[]{rollNo});

            if (rowsAffected > 0) {
                Toast.makeText(this, rowsAffected + " student(s) deleted", Toast.LENGTH_SHORT).show();
                clearInputFields();
            } else {
                Toast.makeText(this, "No student deleted", Toast.LENGTH_SHORT).show();
            }
        } catch (Exception e) {
            Toast.makeText(this, "Error: " + e.getMessage(), Toast.LENGTH_SHORT).show();
        }
    }

    // Select all students from the database
    public void selectStudents(View view) {
        SQLiteDatabase db = dbHelper.getReadableDatabase();

        try {
            Cursor cursor = db.query("student", new String[]{"name","roll_no","cgpa"}, null, null, null, null, null);

            StringBuilder result = new StringBuilder("Student Data:\n");
            //StringBuilder is commonly used when you need to concatenate multiple strings in a loop or build a string dynamically
            if (cursor != null) {
                if (cursor.moveToFirst()) {
                    do {
                        @SuppressLint("Range") String name = cursor.getString(cursor.getColumnIndex("name"));
                        @SuppressLint("Range") String rollNo = cursor.getString(cursor.getColumnIndex("roll_no"));
                        @SuppressLint("Range") double cgpa = cursor.getDouble(cursor.getColumnIndex("cgpa"));
                        result.append("Name: ").append(name).append("\nRoll No: ").append(rollNo).append("\nCGPA: ").append(cgpa).append("\n\n");
                    } while (cursor.moveToNext());
                } else {
                    result.append("No students available.");
                }
                cursor.close();
            } else {
                result.append("Cursor is null.");
            }
            tvResult.setText(result.toString());
        } catch (Exception e) {
            Toast.makeText(this, "Error: " + e.getMessage(), Toast.LENGTH_SHORT).show();
        }
    }
    // Clear input fields
    public void clearInputFields() {
        editTextName.getText().clear();
        editTextRollNo.getText().clear();
        editTextCGPA.getText().clear();
    }
}