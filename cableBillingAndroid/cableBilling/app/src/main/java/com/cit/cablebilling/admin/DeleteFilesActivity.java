package com.cit.cablebilling.admin;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import android.app.Activity;
import android.app.ActivityManager;
import android.app.Dialog;
import android.os.Bundle;
import android.view.MenuItem;
import android.widget.Toast;

import com.cit.cablebilling.R;
import com.cit.cablebilling.database.TransactionDB;

public class DeleteFilesActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_delete_files);

        Toolbar toolbar = (Toolbar) findViewById(R.id.toolBar);
        setSupportActionBar(toolbar);

        if(getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        findViewById(R.id.reset).setOnClickListener(v ->{
            Dialog dialog = new Dialog(this);
            dialog.setContentView(R.layout.factory_reset);
            dialog.show();
            dialog.findViewById(R.id.cancelReset).setOnClickListener( va-> dialog.dismiss());
            dialog.findViewById(R.id.acceptReset).setOnClickListener(vb ->((ActivityManager)this.getSystemService(ACTIVITY_SERVICE)).clearApplicationUserData());

        });
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        if(item.getItemId() == android.R.id.home)
            onBackPressed();
        return super.onOptionsItemSelected(item);
    }
}