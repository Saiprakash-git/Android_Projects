package com.cit.cablebilling.user;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.view.MenuItem;
import android.widget.ListView;

import com.cit.cablebilling.R;
import com.cit.cablebilling.database.CustomerAccountDB;

public class DueListActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_due_list);

        Toolbar toolbar = (Toolbar) findViewById(R.id.toolBar);
        setSupportActionBar(toolbar);
        if(getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        callUpdateBalance();
        CustomerAccountDB db=new CustomerAccountDB(this);
        SQLiteDatabase sdb=db.getReadableDatabase();
        Cursor cursor=sdb.rawQuery("Select custName ,custID,previousBalance,currentBalance, id as _id from customerAccount where previousBalance>0 || currentBalance>0",null);
        ListView listView=findViewById(R.id.Due_list);
        CustomCursorAdapter customCursorAdapter=new CustomCursorAdapter(this,cursor,7);
        listView.setAdapter(customCursorAdapter);

    }
    public void callUpdateBalance()
    {
        CustomerAccountDB db=new CustomerAccountDB(this);
        db.updateBalance(this);
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        if(item.getItemId() == android.R.id.home)
            onBackPressed();
        return super.onOptionsItemSelected(item);
    }
}