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

public class AdminChangePasswordActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin_change_password);

        Toolbar toolbar = (Toolbar) findViewById(R.id.toolBar);
        setSupportActionBar(toolbar);

        if(getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        EditText username,oldPassword,newPassword,reEnterNewPassword;
        username=findViewById(R.id.adminUsername);
        oldPassword=findViewById(R.id.adminOldPassword);
        newPassword=findViewById(R.id.adminNewPassword);
        reEnterNewPassword=findViewById(R.id.adminReEnterPassword);
        findViewById(R.id.passwordChangePassword).setOnClickListener(v ->{
            AdminLoginDB AdminLoginDB = new AdminLoginDB(this);
            String usernameString = username.getText().toString();
            String oldPasswordString = oldPassword.getText().toString();
            String newPasswordString = newPassword.getText().toString();
            String reEnterNewPasswordString = reEnterNewPassword.getText().toString();
            if(usernameString.equals("") || oldPasswordString.equals("") ||newPasswordString.equals("") || reEnterNewPasswordString.equals("") )
            {
                if(usernameString.equals("") && oldPasswordString.equals("") && newPasswordString.equals("") && reEnterNewPasswordString.equals(""))
                    Toast.makeText(this, "Enter all the fields !!!", Toast.LENGTH_SHORT).show();
                else if(usernameString.equals(""))
                    Toast.makeText(this, "Enter Username ", Toast.LENGTH_SHORT).show();
                else if(oldPasswordString.equals(""))
                    Toast.makeText(this, "Enter Old Password ", Toast.LENGTH_SHORT).show();
                else if(newPasswordString.equals(""))
                    Toast.makeText(this, "Enter New Password ", Toast.LENGTH_SHORT).show();
                else if(reEnterNewPasswordString.equals(""))
                    Toast.makeText(this, "Re-Enter New Password ", Toast.LENGTH_SHORT).show();
            }
            else if(usernameString.equals("admin"))
                Toast.makeText(this, "Default user password can't changed", Toast.LENGTH_SHORT).show();
            else if(AdminLoginDB.UsernameChecked(usernameString)){
                if(AdminLoginDB.loginCheck(usernameString,oldPasswordString)){
                    if(newPasswordString.equals(reEnterNewPasswordString)){
                        if(AdminLoginDB.changePassword(usernameString,newPasswordString)){
                            Toast.makeText(this, "Password changed Successful", Toast.LENGTH_SHORT).show();
                        }
                        else
                            Toast.makeText(this, "Password changed Failed", Toast.LENGTH_SHORT).show();

                    }
                    else
                        Toast.makeText(this, "Re-Enter Password should match !!!", Toast.LENGTH_SHORT).show();
                }
                else
                    Toast.makeText(this, "Wrong password ... please enter correct password", Toast.LENGTH_SHORT).show();
            }
            else
                Toast.makeText(this, "User not exist !!!", Toast.LENGTH_SHORT).show();
                    });


    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        if(item.getItemId() == android.R.id.home)
            onBackPressed();
        return super.onOptionsItemSelected(item);
    }
}