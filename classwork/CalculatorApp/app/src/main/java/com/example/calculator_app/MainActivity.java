package com.example.calculator_app;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        EditText etxt1 = findViewById(R.id.etxt1);
        EditText etxt2 = findViewById(R.id.etxt2);
        TextView result = findViewById(R.id.result);
        Button add= findViewById(R.id.add);
        Button sub= findViewById(R.id.sub);
        Button mul= findViewById(R.id.mul);
        Button div= findViewById(R.id.div);
        add.setOnClickListener(new View.OnClickListener(){
            @Override
            public void onClick(View view) {
                int num1 = Integer.parseInt(etxt1.getText().toString());
                int num2 = Integer.parseInt(etxt2.getText().toString());
                int sum = num1+num2;
                result.setText("Result:"+sum);

            }

        });
        sub.setOnClickListener(new View.OnClickListener(){
            @Override
            public void onClick(View view) {
                int num1 = Integer.parseInt(etxt1.getText().toString());
                int num2 = Integer.parseInt(etxt2.getText().toString());
                int sub = num1-num2;
                result.setText("Result:"+sub);

            }

        });
        mul.setOnClickListener(new View.OnClickListener(){
            @Override
            public void onClick(View view) {
                int num1 = Integer.parseInt(etxt1.getText().toString());
                int num2 = Integer.parseInt(etxt2.getText().toString());
                int mul = num1*num2;
                result.setText("Result:"+mul);

            }

        });
        div.setOnClickListener(new View.OnClickListener(){
            @Override
            public void onClick(View view) {
                int num1 = Integer.parseInt(etxt1.getText().toString());
                int num2 = Integer.parseInt(etxt2.getText().toString());
                int div = num1/num2;
                result.setText("Result:"+div);

            }

        });
    }
}