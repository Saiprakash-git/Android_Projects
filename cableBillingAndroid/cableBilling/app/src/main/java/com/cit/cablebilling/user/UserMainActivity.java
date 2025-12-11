package com.cit.cablebilling.user;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Handler;
import android.widget.Toast;

import com.cit.cablebilling.BluetoothPrint;
import com.cit.cablebilling.MainActivity;
import com.cit.cablebilling.R;
import com.cit.cablebilling.print.Test;

public class UserMainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_user_main);
        findViewById(R.id.billing).setOnClickListener(v -> startActivity(new Intent(this, BillingActivity.class)));
        findViewById(R.id.reports).setOnClickListener(v -> startActivity(new Intent(this, ReportActivity.class)));
        findViewById(R.id.reprint).setOnClickListener(v ->{
                    SharedPreferences Reprint = getSharedPreferences("Reprint",MODE_PRIVATE);
                    if(Reprint.getBoolean("reprint",false)){
                    BluetoothPrint bluetoothPrint = new BluetoothPrint(UserMainActivity.this);
                    Test test=new Test();
                    test.reprint(bluetoothPrint,Reprint.getString("printData",""));
                    SharedPreferences.Editor edit =Reprint.edit();
                    edit.putBoolean("reprint",false);
                    edit.apply();
                }
                else{
                    Toast.makeText(this, "Reprint already completed", Toast.LENGTH_SHORT).show();
                }
                });
        //findViewById(R.id.manageUser).setOnClickListener(v -> startActivity(new Intent(this, CustomerManagerActivity.class)));
        findViewById(R.id.dueList).setOnClickListener(v -> startActivity(new Intent(this, DueListActivity.class)));
        findViewById(R.id.logout).setOnClickListener(v ->{
            SharedPreferences login = getSharedPreferences("login",MODE_PRIVATE);
            SharedPreferences.Editor edit = login.edit();
            edit.putBoolean("user",false);
            edit.putBoolean("admin",false);
            edit.apply();
            startActivity(new Intent(this, MainActivity.class));
            finish();
        });
    }
}
