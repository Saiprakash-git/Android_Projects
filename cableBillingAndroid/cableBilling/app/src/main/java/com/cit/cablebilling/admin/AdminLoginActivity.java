package com.cit.cablebilling.admin;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.EditText;
import android.widget.Toast;

import com.cit.cablebilling.R;
import com.cit.cablebilling.database.AdminLoginDB;

public class AdminLoginActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin_login);

        findViewById(R.id.loginButton).setOnClickListener(v ->{
            AdminLoginDB adminLoginDB = new AdminLoginDB(this);
            String adminUsername = "admin";
            String adminPassword = "admin";
            if(!adminLoginDB.UsernameChecked(adminUsername))
                adminLoginDB.adminInsert(adminUsername,adminPassword);
            EditText username,password;
            username = findViewById(R.id.admiUsernameEditText);
            password = findViewById(R.id.adminPasswordEditText);
            String usernameString =  username.getText().toString();
            String passwordString =  password.getText().toString();
            if(usernameString.equals("")  || passwordString.equals("")){
                if(usernameString.equals(""))
                    Toast.makeText(this, "Enter Username !!", Toast.LENGTH_SHORT).show();
                else
                    Toast.makeText(this, "Enter Password !!", Toast.LENGTH_SHORT).show();
            }
            else if (adminLoginDB.UsernameChecked(usernameString)){
                if(adminLoginDB.loginCheck(usernameString,passwordString)) {
                    SharedPreferences login = getSharedPreferences("login",MODE_PRIVATE);
                    SharedPreferences.Editor edit = login.edit();
                    edit.putBoolean("admin",true);
                    edit.putBoolean("user",false);
                    edit.apply();
                    startActivity(new Intent(this, AdminMainActivity.class));
                    finish();
                    Toast.makeText(this, "Login Successful", Toast.LENGTH_SHORT).show();
                }
                else
                    Toast.makeText(this, "Wrong Password !!", Toast.LENGTH_SHORT).show();
            }
            else{
                Toast.makeText(this, "Admin doesn't exist !!", Toast.LENGTH_SHORT).show();
            }
        });

    }
}