package com.cit.cablebilling.customer;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import android.app.Dialog;
import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;

import com.cit.cablebilling.R;
import com.cit.cablebilling.database.CustomerAccountDB;
import com.cit.cablebilling.user.BillingDetailsActivity;
import com.cit.cablebilling.user.CustomCursorAdapter;

public class CustomerListActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_customer_list);

        Toolbar toolbar = (Toolbar) findViewById(R.id.toolBar);
        setSupportActionBar(toolbar);

        if(getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        ListView listView=findViewById(R.id.CustomerList);
        CustomerAccountDB db=new CustomerAccountDB(this);
        SQLiteDatabase sdb=db.getReadableDatabase();
        Cursor cursor=sdb.rawQuery("Select custName ,custID, id as _id from customerAccount",null);
        if (cursor != null) {
            CustomCursorAdapter customCursorAdapter = new CustomCursorAdapter(this, cursor, 4);
            listView.setAdapter(customCursorAdapter);
            listView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
                @Override
                public void onItemClick(AdapterView<?> adapterView, View view, int i, long l) {
                    Cursor mcursor = (Cursor) adapterView.getItemAtPosition(i);
                    if (mcursor != null) {
                        String CustID = mcursor.getString(mcursor.getColumnIndexOrThrow("custID"));
                        Intent intent = new Intent(getApplicationContext(), CustomerDetailsActivity.class);
                        intent.putExtra("CustID", CustID);
                        startActivity(intent);
                    }
                }

            });
        }
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        if(item.getItemId() == android.R.id.home)
            onBackPressed();
        return super.onOptionsItemSelected(item);
    }
}