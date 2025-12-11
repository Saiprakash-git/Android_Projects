package com.cit.cablebilling.admin;

import static com.cit.cablebilling.admin.Header_Bill_Activity.addSpacesToFrontAndBack;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import android.app.Dialog;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.MenuItem;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import com.cit.cablebilling.R;
import com.google.android.material.textfield.TextInputLayout;
public class Footer_Bill_Activity extends AppCompatActivity {
    public static String footer,Sfooter;
    int maxLength;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_footer_bill);

        Toolbar toolbar = (Toolbar) findViewById(R.id.toolBar);
        setSupportActionBar(toolbar);

        if(getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        EditText ft=findViewById(R.id.f_Text);
        TextInputLayout textInputLayout=findViewById(R.id.textInputLayout55);
        maxLength=textInputLayout.getCounterMaxLength();
        footer="";
        ft.addTextChangedListener(new TextWatcher() {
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
                    ft.setText(text);
                    ft.setSelection(maxLength);
                }

            }
        });

        findViewById(R.id.footadd).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if(footer==null) {
                    footer = addSpacesToFrontAndBack(String.valueOf(ft.getText()),32)+"\n";
                }
                else
                {
                    footer+= addSpacesToFrontAndBack(String.valueOf(ft.getText()),32)+"\n";
                }
                ft.setText(null);
                Toast.makeText(getApplicationContext(), "LINE ADDED", Toast.LENGTH_SHORT).show();

            }


        });

        findViewById(R.id.footsave).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Sfooter=footer+"\n";
                SharedPreferences sp = getSharedPreferences("footer", MODE_PRIVATE);
                SharedPreferences.Editor ed = sp.edit();
                ed.putString("Sfooter", Sfooter);
                ed.apply();
                Toast.makeText(getApplicationContext(), "FOOTER SAVED", Toast.LENGTH_SHORT).show();

            }
        });
        findViewById(R.id.preview).setOnClickListener(v ->{
            Dialog dialog=new Dialog(this);
            dialog.setContentView(R.layout.dialog);
            TextView textView=dialog.findViewById(R.id.textBox);
            TextView textView2=dialog.findViewById(R.id.Head);
            textView2.setText("FOOTER");
            textView.setText(footer);
            dialog.show();
        });
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        if(item.getItemId() == android.R.id.home)
            onBackPressed();
        return super.onOptionsItemSelected(item);
    }
}