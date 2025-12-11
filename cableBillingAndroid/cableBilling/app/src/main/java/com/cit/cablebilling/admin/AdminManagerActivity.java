package com.cit.cablebilling.admin;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;

import com.cit.cablebilling.R;

public class AdminManagerActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin_manager);

        Toolbar toolbar = (Toolbar) findViewById(R.id.toolBar);
        setSupportActionBar(toolbar);

        if(getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        findViewById(R.id.createAdmin).setOnClickListener(v -> startActivity(new Intent(this, CreateAdminActivity.class)));
        findViewById(R.id.listAdmin).setOnClickListener(v -> startActivity(new Intent(this, ListAdminActivity.class)));
        findViewById(R.id.adminChangePassword).setOnClickListener(v -> startActivity(new Intent(this, AdminChangePasswordActivity.class)) );
        findViewById(R.id.deleteAdmin).setOnClickListener(v ->startActivity(new Intent(this, DeleteAdminActivity.class)));
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        if(item.getItemId() == android.R.id.home)
            onBackPressed();
        return super.onOptionsItemSelected(item);
    }
}