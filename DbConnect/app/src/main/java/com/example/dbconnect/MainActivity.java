package com.example.dbconnect;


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
    private EditText editTextName, editTextEmail;
    private DatabaseHelper databaseHelper;
    private TextView textViewDatabaseContent;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
         databaseHelper = new DatabaseHelper(this);
        editTextName = findViewById(R.id.editTextName);
        editTextEmail = findViewById(R.id.editTextEmail);
        textViewDatabaseContent = findViewById(R.id.textViewDatabaseContent);

        Button buttonInsert = findViewById(R.id.buttonInsert);
        Button buttonShow = findViewById(R.id.buttonShow);
        Button btnUpdate = findViewById(R.id.buttonUpdate);
        Button buttonDelete = findViewById(R.id.buttonDelete);

        buttonInsert.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                ContentValues values = new ContentValues();
                String name = editTextName.getText().toString().trim();
                String email = editTextEmail.getText().toString().trim();

                SQLiteDatabase db = databaseHelper.getWritableDatabase();
                values.put("name", name);
                values.put("email", email);

                long newRowId = db.insert("Bonkers", null, values);
                showToast("A Record Inserted \nRow ID:"+newRowId);
            }
        });

        buttonShow.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                // Execute a query and get a Cursor
                SQLiteDatabase db = databaseHelper.getReadableDatabase();
                Cursor cursor = db.rawQuery("SELECT * FROM Bonkers", null);

                StringBuilder dataStringBuilder = new StringBuilder();

                if (cursor != null) {
                    try {
                        // Move to the first row
                        if (cursor.moveToFirst()) {
                            do {
                                // Retrieve data from columns
                                String name = cursor.getString(cursor.getColumnIndexOrThrow("name"));
                                String email = cursor.getString(cursor.getColumnIndexOrThrow("email"));


                                // Append data to the StringBuilder
                                dataStringBuilder.append("Name: ").append(name)
                                        .append("\nEmail: ").append(email)

                                        .append("\n\n");

                            } while (cursor.moveToNext()); // Move to the next row
                        }
                    } finally {
                        // Close the cursor when done
                        cursor.close();
                    }
                }

                // Display the data in the textViewDatabaseContent
                showDatabaseContent(dataStringBuilder.toString());

                db.close();
            }
        });
        btnUpdate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                SQLiteDatabase db = databaseHelper.getWritableDatabase();
                String name = editTextName.getText().toString().trim();
                String email = editTextEmail.getText().toString().trim();
                if (name.isEmpty()||email.isEmpty() ) {
                   showToast("Please enter All the details");
                    return;
                }

                ContentValues values = new ContentValues();
                values.put("name", name);
                values.put("email", email);
                try {
                    int rowsAffected = db.update("Bonkers", values, "name=?", new String[]{name});

                    if (rowsAffected > 0) {
                        showToast( rowsAffected + " Record(s) updated");
                        clearInputFields();
                    } else {
                     showToast("No Record updated");
                    }
                } catch (Exception e) {
                     showToast("Error: " + e.getMessage());
                }
            }
        });
        buttonDelete.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                String nameToDelete = editTextName.getText().toString().trim();
                String emailToDelete = editTextEmail.getText().toString().trim();

                SQLiteDatabase db = databaseHelper.getWritableDatabase();
                int deletedRows = db.delete("Bonkers", "name = ? AND email = ?", new String[]{nameToDelete, emailToDelete});

                if (deletedRows > 0) {
                    showToast("Deleted " + deletedRows + " rows");
                    editTextName.getText().clear();
                    editTextEmail.getText().clear();
                } else {
                    showToast("No matching rows found for deletion");
                }
                db.close();
            }
        });
    }

    private void showToast(String message) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show();
    }
    private void showDatabaseContent(String content) {
        content = "  Table: "+databaseHelper.getTableName() +"\n \n" + content;
        textViewDatabaseContent.setText(content);
    }
    private void clearInputFields() {
        editTextName.getText().clear();
        editTextEmail.getText().clear();

    }
    }

