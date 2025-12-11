package com.cit.cablebilling.admin;
import android.app.Dialog;
import android.os.Bundle;
import android.os.PersistableBundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;
import android.widget.Toolbar;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import com.cit.cablebilling.R;
import com.cit.cablebilling.database.PackageDB;

import java.util.ArrayList;

public class Add_Package_Activity extends AppCompatActivity {
    private EditText id,packageName,packageCode,packagePrice;
    private String idString,packageNameString,packageCodeString,packagePriceString ,packageTypeString;
    private Button addPackage;
    private ArrayList<String> packageTypeAL;
    private Spinner packageTypeSpinner;

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_package);

            addPackage = findViewById(R.id.addPackage);
            packageTypeSpinner = findViewById(R.id.packageTypeSpinner);
            packageTypeAL = new ArrayList<>();
            packageTypeAL.add("" + 28);
            packageTypeAL.add("" + 29);
            packageTypeAL.add("" + 30);
            packageTypeAL.add("" + 90);
            packageTypeAL.add("" + 180);
            packageTypeAL.add("" + 360);
            packageTypeAL.add("MONTHLY");
            ArrayAdapter<String> adapter = new ArrayAdapter(getApplicationContext(), android.R.layout.simple_spinner_item, packageTypeAL);
            packageTypeSpinner.setAdapter(adapter);
         addPackage.setOnClickListener(new View.OnClickListener() {
             @Override
             public void onClick(View view) {
                 id = findViewById(R.id.packageID);
                 packageName = findViewById(R.id.packageName);
                 packageCode = findViewById(R.id.packageCode);
                 packagePrice = findViewById(R.id.packagePrice);
                 idString = id.getText().toString();
                 packageNameString = packageName.getText().toString();
                 packageCodeString = packageCode.getText().toString();
                 packagePriceString = packagePrice.getText().toString();
                 packageTypeString = packageTypeSpinner.getSelectedItem().toString();
                 if (idString.equals("") || packageNameString.equals("") || packageCodeString.equals("") || packagePriceString.equals("")) {
                     if (idString.equals("") && packageNameString.equals("") && packageCodeString.equals("") && packagePriceString.equals(""))
                         Toast.makeText( getApplicationContext() ,"Enter all fields ", Toast.LENGTH_SHORT).show();
                     else if (idString.equals(""))
                         Toast.makeText( getApplicationContext() ,"Enter Package ID", Toast.LENGTH_SHORT).show();
                     else if (packageNameString.equals(""))
                         Toast.makeText( getApplicationContext() ,"Enter Package Name", Toast.LENGTH_SHORT).show();
                     else if (packageCodeString.equals(""))
                         Toast.makeText( getApplicationContext() ,"Enter Package Code", Toast.LENGTH_SHORT).show();
                     else if (packagePriceString.equals(""))
                         Toast.makeText( getApplicationContext() ,"Enter Package Price", Toast.LENGTH_SHORT).show();
                 } else {
                     PackageDB packageDB = new PackageDB(getApplicationContext());

                     if (packageDB.insertPackage(idString, packageNameString, packageCodeString, packagePriceString, packageTypeString)) {
                         Toast.makeText(getApplicationContext() ,"Package Added Successful", Toast.LENGTH_SHORT).show();

                     } else
                         Toast.makeText(getApplicationContext() ,"Package Added Failed!!", Toast.LENGTH_SHORT).show();
                 }
             }
         });
        }
}


