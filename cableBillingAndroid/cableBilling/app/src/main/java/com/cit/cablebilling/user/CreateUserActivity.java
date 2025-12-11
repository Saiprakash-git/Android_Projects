package com.cit.cablebilling.user;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import android.os.Bundle;
import android.view.MenuItem;
import android.widget.EditText;
import android.widget.Toast;

import com.cit.cablebilling.R;
import com.cit.cablebilling.database.UserLoginDB;

public class CreateUserActivity extends AppCompatActivity {
EditText username,password,reEnterPassword;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_user_create);

        Toolbar toolbar = (Toolbar) findViewById(R.id.toolBar);
        setSupportActionBar(toolbar);

        if(getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        username=findViewById(R.id.createUserUsername);
        password=findViewById(R.id.createUserPassword);
        reEnterPassword=findViewById(R.id.createUserReEnterPassword);
        findViewById(R.id.loginButton).setOnClickListener(v ->{

            String usernameString = username.getText().toString();
            String passwordString = password.getText().toString();
            String reEnterPasswordString = reEnterPassword.getText().toString();
            UserLoginDB userLoginDB = new UserLoginDB(this);
            if(usernameString.equals("") || passwordString.equals("") || reEnterPasswordString.equals("") ){
                if(usernameString.equals("") )
                    Toast.makeText(this, "Enter Username", Toast.LENGTH_SHORT).show();
                else if(passwordString.equals("") )
                    Toast.makeText(this, "Enter Password", Toast.LENGTH_SHORT).show();
                else
                    Toast.makeText(this, "Re-Enter Password", Toast.LENGTH_SHORT).show();
            }else if (!userLoginDB.UsernameChecked(usernameString)){
                    if(passwordString.equals(reEnterPasswordString)){
                                if(userLoginDB.userInsert(usernameString,passwordString)) {
                                    Toast.makeText(this, "Registration Successful", Toast.LENGTH_SHORT).show();
                                    finish();
                                }
                            else
                                    Toast.makeText(this, "Unsuccessful", Toast.LENGTH_SHORT).show();
                    }
                    else
                        Toast.makeText(this, "  ", Toast.LENGTH_SHORT).show();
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
<?xml version="1.0" encoding="utf-8"?>
<androidx.constraintlayout.widget.ConstraintLayout xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    xmlns:tools="http://schemas.android.com/tools"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    tools:context=".user.CreateUserActivity">
    <TextView
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:text="CREATE USER"
        android:textAlignment="center"
        android:textSize="40dp"
        android:textStyle="bold"
        app:layout_constraintBottom_toBottomOf="parent"
        app:layout_constraintEnd_toEndOf="parent"
        app:layout_constraintStart_toStartOf="parent"
        app:layout_constraintTop_toTopOf="parent"
        app:layout_constraintVertical_bias="0.0" />
    <com.google.android.material.textfield.TextInputLayout

        android:layout_width="300dp"
        android:layout_height="70dp"
        android:hint="Username"
        app:layout_constraintBottom_toBottomOf="parent"
        app:layout_constraintEnd_toEndOf="parent"
        app:layout_constraintHorizontal_bias="0.5"
        app:layout_constraintStart_toStartOf="parent"
        app:layout_constraintTop_toTopOf="parent"
        app:layout_constraintVertical_bias="0.3">

        <EditText
            android:id="@+id/createUserUsername"
            android:layout_width="match_parent"
            android:layout_height="match_parent"
            android:inputType="text"/>

    </com.google.android.material.textfield.TextInputLayout>
    <com.google.android.material.textfield.TextInputLayout

        android:layout_width="300dp"
        android:layout_height="70dp"
        android:hint="Password"
        app:passwordToggleEnabled="true"

        app:layout_constraintBottom_toBottomOf="parent"
        app:layout_constraintEnd_toEndOf="parent"
        app:layout_constraintHorizontal_bias="0.5"
        app:layout_constraintStart_toStartOf="parent"
        app:layout_constraintTop_toTopOf="parent"
        app:layout_constraintVertical_bias="0.45">
        <EditText
            android:id="@+id/createUserPassword"
            android:layout_width="match_parent"
            android:layout_height="match_parent"
            android:inputType="textPassword"/>
    </com.google.android.material.textfield.TextInputLayout>

    <com.google.android.material.textfield.TextInputLayout

        android:layout_width="300dp"
        android:layout_height="70dp"
        android:hint="Re-Enter Password"
        app:passwordToggleEnabled="true"

        app:layout_constraintBottom_toBottomOf="parent"
        app:layout_constraintEnd_toEndOf="parent"
        app:layout_constraintHorizontal_bias="0.5"
        app:layout_constraintStart_toStartOf="parent"
        app:layout_constraintTop_toTopOf="parent"
        app:layout_constraintVertical_bias="0.6">
        <EditText
            android:id="@+id/createUserReEnterPassword"
            android:layout_width="match_parent"
            android:layout_height="match_parent"
            android:inputType="textPassword"/>
    </com.google.android.material.textfield.TextInputLayout>
    <Button
        android:id="@+id/loginButton"
        android:layout_width="120dp"
        android:layout_height="60dp"
        android:text="Sign Up"
        android:textSize="20dp"
        android:textStyle="bold"
        app:cornerRadius="10dp"
        app:layout_constraintBottom_toBottomOf="parent"
        app:layout_constraintEnd_toEndOf="parent"
        app:layout_constraintHorizontal_bias="0.498"
        app:layout_constraintStart_toStartOf="parent"
        app:layout_constraintTop_toTopOf="parent"
        app:layout_constraintVertical_bias="0.9" />

</androidx.constraintlayout.widget.ConstraintLayout>
* */