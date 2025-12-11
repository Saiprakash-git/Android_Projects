
package com.cit.cablebilling.admin;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;

import com.cit.cablebilling.R;
import com.cit.cablebilling.customer.CustomerListActivity;
import com.cit.cablebilling.user.CustomerManagerActivity;
import com.cit.cablebilling.user.UserManagerActivity;

public class SettingsActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_settings);

        Toolbar toolbar = (Toolbar) findViewById(R.id.toolBar);
        setSupportActionBar(toolbar);

        if(getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        findViewById(R.id.adminManager).setOnClickListener(v -> startActivity(new Intent(this, AdminManagerActivity.class)));
        findViewById(R.id.userManager).setOnClickListener(v -> startActivity(new Intent(this, UserManagerActivity.class)));
        findViewById(R.id.BranchCode).setOnClickListener(v -> startActivity(new Intent(this, BranchCodeActivity.class)));
        findViewById(R.id.manageUser).setOnClickListener(v -> startActivity(new Intent(this, CustomerManagerActivity.class)));
        findViewById(R.id.packageManager).setOnClickListener(v -> startActivity(new Intent(this, PackageListAcitivity.class)));
        findViewById(R.id.addHeader).setOnClickListener(v -> startActivity(new Intent(this, Header_Bill_Activity.class)));
        findViewById(R.id.addFooter).setOnClickListener(v -> startActivity(new Intent(this, Footer_Bill_Activity.class)));
        findViewById(R.id.selectPrintType).setOnClickListener(v ->startActivity(new Intent(getApplicationContext(),selectPrintOption.class)));
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        if(item.getItemId() == android.R.id.home)
            onBackPressed();
        return super.onOptionsItemSelected(item);
    }
}