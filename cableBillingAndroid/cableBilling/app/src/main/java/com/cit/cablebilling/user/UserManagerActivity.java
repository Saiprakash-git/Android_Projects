package com.cit.cablebilling.user;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;

import com.cit.cablebilling.R;
import com.cit.cablebilling.admin.CreateAdminActivity;

public class UserManagerActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_user_manager);

        Toolbar toolbar = (Toolbar) findViewById(R.id.toolBar);
        setSupportActionBar(toolbar);

        if(getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        findViewById(R.id.userChangePassword).setOnClickListener(v -> startActivity(new Intent(this, UserPasswordChangeActivity.class)));
        findViewById(R.id.createUser).setOnClickListener(v -> startActivity(new Intent(this, CreateUserActivity.class)));
        findViewById(R.id.listUser).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(getApplicationContext(),UserListActivity.class));
            }
        });
        findViewById(R.id.deleteUser).setOnClickListener(v -> startActivity(new Intent(this, UserDeleteActivity.class)));

    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        if(item.getItemId() == android.R.id.home)
            onBackPressed();
        return super.onOptionsItemSelected(item);
    }
}