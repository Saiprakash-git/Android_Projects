package com.cit.cablebilling.user;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.MenuItem;
import android.widget.EditText;
import android.widget.Toast;

import com.cit.cablebilling.R;
import com.cit.cablebilling.database.UserLoginDB;

public class UserDeleteActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_user_delete);

        Toolbar toolbar = (Toolbar) findViewById(R.id.toolBar);
        setSupportActionBar(toolbar);

        if(getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        EditText username,password;
        username = findViewById(R.id.userUsername);
        password = findViewById(R.id.userPassword);
        findViewById(R.id.delete).setOnClickListener(v ->{
            UserLoginDB userLoginDB = new UserLoginDB(this);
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
            else if (userLoginDB.UsernameChecked(usernameString)){
                if(userLoginDB.loginCheck(usernameString,passwordString)) {
                    AlertDialog.Builder builder = new AlertDialog.Builder(UserDeleteActivity.this);
                    builder.setTitle("DELETE ADMIN ?");
                    builder.setIcon(R.drawable.baseline_delete_24);
                    builder.setMessage("ARE YOU SURE WANT TO DELETE ADMIN ACCOUNT ??");
                    builder.setPositiveButton("okay", new DialogInterface.OnClickListener() {
                        @Override
                        public void onClick(DialogInterface dialogInterface, int i) {
                            userLoginDB.deleteUser(usernameString);
                            Toast.makeText(UserDeleteActivity.this, usernameString+" Account deleted ", Toast.LENGTH_SHORT).show();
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