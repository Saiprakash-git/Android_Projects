package com.cit.cablebilling.admin;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import android.os.Bundle;
import android.view.MenuItem;
import android.widget.EditText;
import android.widget.Toast;

import com.cit.cablebilling.R;
import com.cit.cablebilling.database.AdminLoginDB;

public class CreateAdminActivity extends AppCompatActivity {
    EditText username,password,reEnterPassword;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        Toolbar toolbar = (Toolbar) findViewById(R.id.toolBar);
        setSupportActionBar(toolbar);

        if(getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        setContentView(R.layout.activity_admin_create);
        username=findViewById(R.id.createAdminUsername);
        password=findViewById(R.id.createAdminPassword);
        reEnterPassword=findViewById(R.id.createAdminReEnterPassword);
        findViewById(R.id.loginButton).setOnClickListener(v ->{
            AdminLoginDB adminLoginDB = new AdminLoginDB(this);
            String usernameString = username.getText().toString();
            String passwordString = password.getText().toString();
            String reEnterPasswordString = reEnterPassword.getText().toString();
            if(usernameString.equals("") || passwordString.equals("") || reEnterPasswordString.equals("") ){
                if(usernameString.equals("") && passwordString.equals("") && reEnterPasswordString.equals("") )
                    Toast.makeText(this, "Enter all fields", Toast.LENGTH_SHORT).show();
                else if(usernameString.equals("") )
                    Toast.makeText(this, "Enter Username", Toast.LENGTH_SHORT).show();
                else if(passwordString.equals("") )
                    Toast.makeText(this, "Enter Password", Toast.LENGTH_SHORT).show();
                else
                    Toast.makeText(this, "Re-Enter Password", Toast.LENGTH_SHORT).show();
            }else if (!adminLoginDB.UsernameChecked(usernameString)){
                if(passwordString.equals(reEnterPasswordString)){
                    if(adminLoginDB.adminInsert(usernameString,passwordString)) {
                        Toast.makeText(this, "Registration Successful", Toast.LENGTH_SHORT).show();
                        finish();
                    }
                    else
                        Toast.makeText(this, "Unsuccessful", Toast.LENGTH_SHORT).show();
                }
                else
                    Toast.makeText(this, " Re-Enter password should match..!! ", Toast.LENGTH_SHORT).show();
            }
            else
                Toast.makeText(this, "Username Already existed ... please enter unique name ", Toast.LENGTH_SHORT).show();
        });

    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        if(item.getItemId() == android.R.id.home)
            onBackPressed();
        return super.onOptionsItemSelected(item);
    }
}

/*
*
*
*
*
*
*
* */