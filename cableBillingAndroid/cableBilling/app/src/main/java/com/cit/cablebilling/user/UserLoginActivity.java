package com.cit.cablebilling.user;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.EditText;
import android.widget.Toast;

import com.cit.cablebilling.R;
import com.cit.cablebilling.admin.AdminMainActivity;
import com.cit.cablebilling.database.UserLoginDB;

public class UserLoginActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_user_login);
        EditText username,password;
        username = findViewById(R.id.userUsernameEditText);
        password = findViewById(R.id.userPasswordEditText);

        UserLoginDB UserLoginDb = new UserLoginDB(this);
        findViewById(R.id.loginButton).setOnClickListener(v ->{
            String usernameString = username.getText().toString();
            String passwordString = password.getText().toString();
            if(usernameString.equals("")  || passwordString.equals("")){
                if(usernameString.equals("")  && passwordString.equals(""))
                    Toast.makeText(this, "Enter Username and Password", Toast.LENGTH_SHORT).show();
                if(usernameString.equals(""))
                    Toast.makeText(this, "Enter Username !!", Toast.LENGTH_SHORT).show();
                else
                    Toast.makeText(this, "Enter Password !!", Toast.LENGTH_SHORT).show();
            }
            else if (UserLoginDb.UsernameChecked(usernameString)) {
                    if(UserLoginDb.loginCheck(usernameString,passwordString)) {
                        Toast.makeText(this, "Login Successful", Toast.LENGTH_SHORT).show();
                        SharedPreferences login = getSharedPreferences("login",MODE_PRIVATE);
                        SharedPreferences.Editor edit = login.edit();
                        edit.putBoolean("user",true);
                        edit.putBoolean("admin",false);
                        edit.apply();
                        startActivity(new Intent(this, UserMainActivity.class));
                        finish();
                        }
                        else
                            Toast.makeText(this, "Wrong Password !!", Toast.LENGTH_SHORT).show();
                        }
                else{
                            Toast.makeText(this, "User doesn't exist !!", Toast.LENGTH_SHORT).show();
                    }
        });

    }
}