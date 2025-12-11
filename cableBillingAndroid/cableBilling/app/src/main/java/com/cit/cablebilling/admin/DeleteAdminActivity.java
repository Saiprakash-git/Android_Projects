package com.cit.cablebilling.admin;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.widget.EditText;
import android.widget.Toast;

import com.cit.cablebilling.MainActivity;
import com.cit.cablebilling.R;
import com.cit.cablebilling.database.AdminLoginDB;

public class DeleteAdminActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_delete_admin);

        Toolbar toolbar = (Toolbar) findViewById(R.id.toolBar);
        setSupportActionBar(toolbar);

        if(getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        EditText username,password;
        username = findViewById(R.id.adminUsername);
        password = findViewById(R.id.adminPassword);
        findViewById(R.id.delete).setOnClickListener(v ->{
            AdminLoginDB  adminLoginDB = new AdminLoginDB(this);
            String usernameString =  username.getText().toString();
            String passwordString =  password.getText().toString();
            if(usernameString.equals("")  || passwordString.equals("")){
                if(usernameString.equals("")  && passwordString.equals(""))
                    Toast.makeText(this, "Enter all the fields ", Toast.LENGTH_SHORT).show();
               else if(usernameString.equals(""))
                    Toast.makeText(this, "Enter Username !!", Toast.LENGTH_SHORT).show();
                else
                    Toast.makeText(this, "Enter Password !!", Toast.LENGTH_SHORT).show();
            }
            else if(usernameString.equals("admin"))
                Toast.makeText(this, "DEFAULT ADMIN CAN'T DELETE ", Toast.LENGTH_SHORT).show();
            else if (adminLoginDB.UsernameChecked(usernameString)){
                if(adminLoginDB.loginCheck(usernameString,passwordString)) {
                    AlertDialog.Builder builder = new AlertDialog.Builder(DeleteAdminActivity.this);
                    builder.setTitle("DELETE ADMIN ?");
                    builder.setIcon(R.drawable.baseline_delete_24);
                    builder.setMessage("ARE YOU SURE WANT TO DELETE ADMIN ACCOUNT ??");
                    builder.setPositiveButton("okay", new DialogInterface.OnClickListener() {
                        @Override
                        public void onClick(DialogInterface dialogInterface, int i) {
                                adminLoginDB.deleteAdmin(usernameString);
                            Toast.makeText(DeleteAdminActivity.this, usernameString+" Account deleted ", Toast.LENGTH_SHORT).show();
                        }
                    });
                    builder.setNegativeButton("cancel", new DialogInterface.OnClickListener() {
                        @Override
                        public void onClick(DialogInterface dialogInterface, int i) {
                        }
                    });
                    builder.show();
                }
                else
                    Toast.makeText(this, "Wrong Password !!", Toast.LENGTH_SHORT).show();
            }
            else{
                Toast.makeText(this, "Admin doesn't exist !!", Toast.LENGTH_SHORT).show();
            }
        });
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        if(item.getItemId() == android.R.id.home)
            onBackPressed();
        return super.onOptionsItemSelected(item);
    }
}