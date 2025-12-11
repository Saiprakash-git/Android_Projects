package com.cit.cablebilling.admin;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

import android.app.Dialog;
import android.content.ContentValues;
import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.Color;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.ListView;
import android.widget.Spinner;
import android.widget.Toast;


import com.cit.cablebilling.R;
import com.cit.cablebilling.customer.CustomerDetailsActivity;
import com.cit.cablebilling.database.AdminLoginDB;
import com.cit.cablebilling.database.PackageDB;
import com.cit.cablebilling.user.CustomCursorAdapter;

import java.util.ArrayList;

public class PackageListAcitivity extends AppCompatActivity {
    CardView emptyImage ;
    private EditText id,packageName,packageCode,packagePrice;
    private String idString,packageNameString,packageCodeString,packagePriceString ,packageTypeString;
    private Button addPackage;
    private ArrayList<String> packageTypeAL;
    private Spinner packageTypeSpinner;
    ArrayAdapter<String> adapter;
    ListView listView;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_package_list_acitivity);
        emptyImage = findViewById(R.id.nothingImage);
        CardView Add_button=findViewById(R.id.addButton);
        packageTypeAL = new ArrayList<>();
        packageTypeAL.add("" + 28);
        packageTypeAL.add("" + 29);
        packageTypeAL.add("" + 30);
        packageTypeAL.add("" + 90);
        packageTypeAL.add("" + 180);
        packageTypeAL.add("" + 360);
        packageTypeAL.add("MONTHLY");
        adapter = new ArrayAdapter(getApplicationContext(), android.R.layout.simple_spinner_item, packageTypeAL);
        Add_button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Dialog dialog2=new Dialog(PackageListAcitivity.this,R.style.Dialogbox_border);
                dialog2.setContentView(R.layout.activity_add_package);
                packageTypeSpinner = dialog2.findViewById(R.id.packageTypeSpinner);

                packageTypeSpinner.setAdapter(adapter);
                dialog2.show();
                addPackage = dialog2.findViewById(R.id.addPackage);


                addPackage.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        id = dialog2.findViewById(R.id.packageID);

                        packageName = dialog2.findViewById(R.id.packageName);
                        packageCode = dialog2.findViewById(R.id.packageCode);
                        packagePrice = dialog2.findViewById(R.id.packagePrice);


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
                                dialog2.dismiss();

                            } else
                                Toast.makeText(getApplicationContext() ,"Package Added Failed!!", Toast.LENGTH_SHORT).show();
                        }
                        PackageList();
                        id.setText("");
                        packageName.setText("");
                        packageCode.setText("");
                        packagePrice.setText("");
                    }
                });
                dialog2.findViewById(R.id.cancelPackage).setOnClickListener(v ->{
                    dialog2.dismiss();
                });
            }
        });
        /*listView = findViewById(R.id.package_list);
        if(listView!=null) {
            PackageList();
                listView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
                    @Override
                    public void onItemClick(AdapterView<?> adapterView, View view, int i, long l) {
                        Cursor mcursor = (Cursor) adapterView.getItemAtPosition(i);
                        if (mcursor != null) {
                            String code= mcursor.getString(mcursor.getColumnIndexOrThrow("code"));
                            String name= mcursor.getString(mcursor.getColumnIndexOrThrow("name"));
                            String type= mcursor.getString(mcursor.getColumnIndexOrThrow("type"));
                            String price= mcursor.getString(mcursor.getColumnIndexOrThrow("price"));
                            Dialog dialog=new Dialog(PackageListAcitivity.this,R.style.Dialogbox_border);
                            dialog.setContentView(R.layout.package_details_dialog);
                            EditText editText=dialog.findViewById(R.id.PackageNameText);
                            EditText editText2=dialog.findViewById(R.id.PackageCodeText);
                             Spinner spinner=dialog.findViewById(R.id.PackageTypeText);
                            EditText editText4=dialog.findViewById(R.id.PackagePriceText);
                            editText.setText(name);
                            editText2.setText(code);
                            ArrayAdapter<String> arrayAdapter=new ArrayAdapter<String>(getApplicationContext(),android.R.layout.simple_spinner_item);
                            arrayAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
                            arrayAdapter.add(type);
                            spinner.setAdapter(arrayAdapter);
                            spinner.setSelection(0);
                            editText4.setText(price);
                            Button save= dialog.findViewById(R.id.SaveUpdatePackage);
                            Button update= dialog.findViewById(R.id.updatePackage);
                            spinner.setEnabled(false);
                            spinner.setFocusable(false);
                            save.setClickable(false);
                            save.setFocusable(false);
                            update.setClickable(true);
                            update.setFocusable(true);
                            dialog.show();
                            dialog.findViewById(R.id.updatePackage).setOnClickListener(new View.OnClickListener() {
                                @Override
                                public void onClick(View view) {
                                    editText.setEnabled(true);
                                    editText.setTextIsSelectable(true);
                                    editText.setFocusable(true);
                                    editText2.setEnabled(true);
                                    editText2.setTextIsSelectable(true);
                                    editText2.setFocusable(true);
                                    spinner.setEnabled(true);
                                    spinner.setFocusable(true);
                                    editText4.setEnabled(true);
                                    editText4.setTextIsSelectable(true);
                                    editText4.setFocusable(true);
                                    spinner.setAdapter(adapter);
                                    for (int k = 0; k < adapter.getCount(); k++) {
                                        if (adapter.getItem(k).toString().equals(type)) {
                                            spinner.setSelection(k);
                                            break;
                                        }
                                             // Exit the loop when a match is found
                                        }

                                    Button save= dialog.findViewById(R.id.SaveUpdatePackage);
                                    Button update= dialog.findViewById(R.id.updatePackage);
                                    save.setClickable(true);
                                    save.setFocusable(true);
                                    update.setClickable(false);
                                    update.setFocusable(false);
                                    int  green = Color.parseColor("#079E67");
                                    int gray=Color.parseColor("#8F9A96");
                                    save.setBackgroundColor(green);
                                    update.setBackgroundColor(gray);
                                }
                            });
                            dialog.findViewById(R.id.SaveUpdatePackage).setOnClickListener(new View.OnClickListener() {
                                @Override
                                public void onClick(View view) {
                                    PackageDB pdb=new PackageDB(getApplicationContext());
                                    SQLiteDatabase db=pdb.getWritableDatabase();
                                    ContentValues cv = new ContentValues();
                                    cv.put("name",editText.getText().toString());
                                    cv.put("code",editText2.getText().toString());
                                    cv.put("price",editText4.getText().toString());
                                    cv.put("type",spinner.getSelectedItem().toString());
                                    db.update("package",cv,"name=?",new String[]{name});
                                    PackageList();
                                    Button save= dialog.findViewById(R.id.SaveUpdatePackage);
                                    Button update= dialog.findViewById(R.id.updatePackage);
                                    save.setClickable(false);
                                    save.setFocusable(false);
                                    update.setClickable(true);
                                    update.setFocusable(true);
                                    int  green = Color.parseColor("#079E67");
                                    int gray=Color.parseColor("#8F9A96");
                                    save.setBackgroundColor(gray);
                                    update.setBackgroundColor(green);
                                    editText.setEnabled(false);
                                    editText.setTextIsSelectable(false);
                                    editText.setFocusable(false);
                                    editText2.setEnabled(false);
                                    editText2.setTextIsSelectable(false);
                                    editText2.setFocusable(false);
                                    spinner.setEnabled(false);
                                    spinner.setFocusable(false);
                                    editText4.setEnabled(false);
                                    editText4.setTextIsSelectable(false);
                                    editText4.setFocusable(false);
                                    dialog.dismiss();
                                }
                            });
                        }
                    }
                });

        }*/
    }
    private void PackageList() {
        PackageDB sdb = new PackageDB(this);
        SQLiteDatabase db = sdb.getReadableDatabase();
        Cursor cursor = db.rawQuery("Select name, code, type, price, id as _id from package", null);

        if (cursor != null && cursor.getCount() > 0) {
            emptyImage.setVisibility(View.GONE);
            listView.setVisibility(View.VISIBLE);
            CustomCursorAdapter customCursorAdapter = new CustomCursorAdapter(this, cursor, 5);
            listView.setAdapter(customCursorAdapter);
        } else {
            emptyImage.setVisibility(View.VISIBLE);
            listView.setVisibility(View.GONE);
        }
    }

}