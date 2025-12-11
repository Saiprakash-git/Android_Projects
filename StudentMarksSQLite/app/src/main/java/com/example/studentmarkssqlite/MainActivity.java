package com.example.studentmarkssqlite;
import android.annotation.SuppressLint;
import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TableLayout;
import android.widget.TableRow;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private MyDBHelper dbHelper;
    private EditText editTextName, editTextRollNo, editTextCGPA;
    private TextView tvResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        dbHelper = new MyDBHelper(this);
        editTextName = findViewById(R.id.editTextName);
        editTextRollNo = findViewById(R.id.editTextRollNo);
        editTextCGPA = findViewById(R.id.editTextCGPA);


        Button btnInsert = findViewById(R.id.btnInsert);
        Button btnUpdate = findViewById(R.id.btnUpdate);
        Button btnDelete = findViewById(R.id.btnDelete);
        Button btnSelect = findViewById(R.id.btnSelect);

        // Insert button click listener
        btnInsert.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                insertStudent();
            }
        });

        // Update button click listener
        btnUpdate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                updateStudent();
            }
        });

        // Delete button click listener
        btnDelete.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                deleteStudent();
            }
        });

        // Select button click listener
        btnSelect.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                selectStudents();
            }
        });
    }

    // Insert student into the database
    private void insertStudent() {
        SQLiteDatabase db = dbHelper.getWritableDatabase();

        String name = editTextName.getText().toString().trim();
        String rollNo = editTextRollNo.getText().toString().trim();
        String cgpaStr = editTextCGPA.getText().toString().trim();

        if (name.isEmpty() || rollNo.isEmpty() || cgpaStr.isEmpty()) {
            Toast.makeText(this, "Please enter all fields", Toast.LENGTH_SHORT).show();
            return;
        }
        double cgpa = 0;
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
          if(cgpa!=0){   newRowId = db.insertOrThrow("student", null, values);}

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
    private void updateStudent() {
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
    private void deleteStudent() {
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
    public void selectStudents() {
        SQLiteDatabase db = dbHelper.getReadableDatabase();

        // Find the TableLayout
        TableLayout tableLayout = findViewById(R.id.tableLayout);
        tableLayout.removeAllViews();
 // Clear existing rows

        try {
            Cursor cursor = db.query("student", new String[]{"name","roll_no","cgpa"}, null, null, null, null, null);

            if (cursor != null) {
                while (cursor.moveToNext()) {
                    @SuppressLint("Range") String name = cursor.getString(cursor.getColumnIndex("name"));
                    @SuppressLint("Range") String rollNo = cursor.getString(cursor.getColumnIndex("roll_no"));
                    @SuppressLint("Range") double cgpa = cursor.getDouble(cursor.getColumnIndex("cgpa"));

                    TableRow row = new TableRow(this);
                    TableRow.LayoutParams layoutParams = new TableRow.LayoutParams(TableRow.LayoutParams.MATCH_PARENT, TableRow.LayoutParams.WRAP_CONTENT);
                    row.setLayoutParams(layoutParams);

                    // Add TextViews for each column
                    addTextViewToRow(row, name);
                    addTextViewToRow(row, rollNo);
                    addTextViewToRow(row, String.valueOf(cgpa));

                    // Add the TableRow to the TableLayout
                    tableLayout.addView(row);
                }

                cursor.close();
            } else {
                // Handle case where cursor is null
                Toast.makeText(this,"no data in table", Toast.LENGTH_SHORT).show();
            }

        } catch (Exception e) {
            Toast.makeText(this, "Error: " + e.getMessage(), Toast.LENGTH_SHORT).show();
        }
    }

    // Helper method to add TextView to TableRow
    private void addTextViewToRow(TableRow row, String text) {
        TextView textView = new TextView(this);
        textView.setText(text);
        textView.setLayoutParams(new TableRow.LayoutParams(TableRow.LayoutParams.WRAP_CONTENT, TableRow.LayoutParams.WRAP_CONTENT));
        textView.setPadding(8, 8, 8, 8);
        row.addView(textView);
    }
    // Clear input fields
    private void clearInputFields() {
        editTextName.getText().clear();
        editTextRollNo.getText().clear();
        editTextCGPA.getText().clear();
    }
}
