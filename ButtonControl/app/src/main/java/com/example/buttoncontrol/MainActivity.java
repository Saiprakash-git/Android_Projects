package com.example.buttoncontrol;

import androidx.appcompat.app.AppCompatActivity;

import android.view.View;
import android.widget.*;
import android.os.Bundle;

public class MainActivity extends AppCompatActivity {
    EditText e1, e2;
    TextView result;
    Button addbtn,subbtn, mulbtn, divbtn;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        e1 = findViewById(R.id.etxt1);
        e2 = findViewById(R.id.etxt2);
        addbtn = findViewById(R.id.addbtn);
        subbtn = findViewById(R.id.subbtn);
        mulbtn = findViewById(R.id.mulbtn);
        divbtn = findViewById(R.id.divbtn);

        int num1 = Integer.parseInt(e1.getText().toString());
        int num2 = Integer.parseInt(e2.getText().toString());

        addbtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                int add= num1 + num2;
                result.setText(""+add);
            }
        });
        subbtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                int add= num1 - num2;
                result.setText(""+add);
            }
        });
        mulbtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                int add= num1 *num2;
                result.setText(""+add);
            }
        });
        divbtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                int add= num1 / num2;
                result.setText(""+add);
            }
        });
    }
}