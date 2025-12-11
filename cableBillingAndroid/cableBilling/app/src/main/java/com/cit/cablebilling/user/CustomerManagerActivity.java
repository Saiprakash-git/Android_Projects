package com.cit.cablebilling.user;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;

import com.cit.cablebilling.R;
import com.cit.cablebilling.admin.UploadDownloadActivity;
import com.cit.cablebilling.customer.CreateCustomerActivity;
import com.cit.cablebilling.customer.CustomerListActivity;
import com.cit.cablebilling.customer.UpdateCustomer;

public class CustomerManagerActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_customer_manager);

        Toolbar toolbar = (Toolbar) findViewById(R.id.toolBar);
        setSupportActionBar(toolbar);

        if(getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        findViewById(R.id.createCustomer).setOnClickListener(v -> startActivity(new Intent(this, CreateCustomerActivity.class)));
        findViewById(R.id.updateCustomer).setOnClickListener(v -> startActivity(new Intent(this, UpdateCustomer.class)));
        findViewById(R.id.listCustomer).setOnClickListener(v -> startActivity(new Intent(this, CustomerListActivity.class)));
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        if(item.getItemId() == android.R.id.home)
            onBackPressed();
        return super.onOptionsItemSelected(item);
    }
}