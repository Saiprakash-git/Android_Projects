package com.cit.cablebilling.admin;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import android.os.Bundle;

import com.cit.cablebilling.R;
import android.app.Dialog;
import android.content.SharedPreferences;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.MenuItem;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import com.google.android.material.textfield.TextInputLayout;

public class Header_Bill_Activity extends AppCompatActivity {
    public static String header,Sheader;
    int maxLength;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_header_bill);

        Toolbar toolbar = (Toolbar) findViewById(R.id.toolBar);
        setSupportActionBar(toolbar);

        if(getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        EditText ht=findViewById(R.id.h_Text);
        TextInputLayout textInputLayout=findViewById(R.id.textInputLayout55);
        maxLength=textInputLayout.getCounterMaxLength();
        header="";
        ht.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {

            }

            @Override
            public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {

            }

            @Override
            public void afterTextChanged(Editable editable) {
                int currentLength = editable.toString().length();
                int remainingChars = maxLength - currentLength;
                if (remainingChars >= 0) {
                    textInputLayout.setHelperText(("Remaining characters: "+remainingChars));
                } else {
                    textInputLayout.setHelperText(null); // Remove helper text if no characters remaining
                    String text = editable.toString().substring(0, maxLength);
                    ht.setText(text);
                    ht.setSelection(maxLength);
                }

            }
        });

        findViewById(R.id.headadd).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                if (header == null) {
                    header = addSpacesToFrontAndBack(String.valueOf(ht.getText()), 32) + "\n";
                } else {
                    header += addSpacesToFrontAndBack(String.valueOf(ht.getText()), 32) + "\n";
                }
                ht.setText(null);
                Toast.makeText(getApplicationContext(), "LINE ADDED", Toast.LENGTH_SHORT).show();


            }


        });




        findViewById(R.id.headsave).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                Sheader=header;

                SharedPreferences sp = getSharedPreferences("header", MODE_PRIVATE);
                SharedPreferences.Editor ed = sp.edit();
                ed.putString("Sheader", Sheader);
                ed.apply();
                Toast.makeText(Header_Bill_Activity.this, "HEADER SAVED", Toast.LENGTH_SHORT).show();

            }
        });
        findViewById(R.id.preview2).setOnClickListener(v ->{
            Dialog dialog=new Dialog(this);
            dialog.setContentView(R.layout.dialog);
            TextView textView=dialog.findViewById(R.id.textBox);
            textView.setText(header);
            dialog.show();
        });
    }
    public static String addSpacesToFrontAndBack(String input, int maxChars) {
        int inputLength = input.length();

        if (inputLength >= maxChars) {
            // If the input string is already longer than or equal to maxChars, return it as is.
            return input;
        } else {
            // Calculate the number of spaces to add before and after the input string.
            int spacesToAdd = maxChars - inputLength;
            int spacesBefore = spacesToAdd / 2;
            int spacesAfter = spacesToAdd - spacesBefore;

            // Create the result string with spaces added equally at the beginning and end.
            StringBuilder result = new StringBuilder();
            for (int i = 0; i < spacesBefore; i++) {
                result.append(" ");
            }
            result.append(input);
            for (int i = 0; i < spacesAfter; i++) {
                result.append(" ");
            }

            return result.toString();
        }
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        if(item.getItemId() == android.R.id.home)
            onBackPressed();
        return super.onOptionsItemSelected(item);
    }
}
