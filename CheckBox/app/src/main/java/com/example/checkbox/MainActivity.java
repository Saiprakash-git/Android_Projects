package com.example.checkbox;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.CheckBox;
import android.widget.TextView;

public class MainActivity extends AppCompatActivity {
    CheckBox cjava, cpython, cnet;
    TextView tjava, tpython, tnet;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        cjava = findViewById(R.id.java);
        cpython = findViewById(R.id.python);
        cnet = findViewById(R.id.net);

        tjava = findViewById(R.id.javatxt);
        tpython = findViewById(R.id.pythontxt);
        tnet = findViewById(R.id.nettxt);
        tjava.setVisibility(View.GONE);
        tpython.setVisibility(View.GONE);
        tnet.setVisibility(View.GONE);
        setCheckBoxListener(cjava, tjava);
        setCheckBoxListener(cpython, tpython);
        setCheckBoxListener(cnet, tnet);
    }

    private void setCheckBoxListener(final CheckBox checkBox, final TextView textView) {
        checkBox.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                textView.setVisibility(checkBox.isChecked() ? View.VISIBLE : View.GONE);
            }
        });
    }
}
