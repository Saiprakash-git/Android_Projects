package com.cit.cablebilling.admin;

import androidx.appcompat.app.AppCompatActivity;

import android.app.Dialog;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import com.cit.cablebilling.R;
import com.cit.cablebilling.database.PackageDB;

import java.util.ArrayList;

public class PackageManager extends AppCompatActivity {

    private EditText id,packageName,packageCode,packagePrice;
    private String idString,packageNameString,packageCodeString,packagePriceString ,packageTypeString;
    private Button addPackage;
    private  ArrayList<String> packageTypeAL;
    private Spinner packageTypeSpinner;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_package_manager);
      findViewById(R.id.addPackage).setOnClickListener(new View.OnClickListener() {
          @Override
          public void onClick(View view) {
              startActivity(new Intent(getApplicationContext(),Add_Package_Activity.class));
          }
      });
        findViewById(R.id.listPackage).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(getApplicationContext(),PackageListAcitivity.class));
            }
        });
        findViewById(R.id.upatePackage).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(getApplicationContext(),PackageListAcitivity.class));
            }
        });
    }
}