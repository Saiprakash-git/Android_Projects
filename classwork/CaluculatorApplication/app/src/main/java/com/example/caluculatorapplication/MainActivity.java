package com.example.caluculatorapplication;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.*;
import android.view.*;
public class MainActivity extends AppCompatActivity {
    EditText firstnum,secondnum;
    TextView r;
    Button bt;
    double a,b,c;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        firstnum=findViewById(R.id.first);
        secondnum=findViewById(R.id.second);
        r=findViewById(R.id.result);
        bt=findViewById(R.id.buttonadd);
        bt.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                a=Double.parseDouble(firstnum.getText().toString());
                b=Double.parseDouble(secondnum.getText().toString());
                c=a+b;
                r.setText("Sum="+c);
            }
        });
    }
}