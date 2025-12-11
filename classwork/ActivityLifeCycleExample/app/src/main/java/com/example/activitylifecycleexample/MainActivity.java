package com.example.activitylifecycleexample;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.util.Log;
import android.widget.*;

public class MainActivity extends AppCompatActivity {
    String tagname="Lifecycle";
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        //Log.i(tagname,"onCreate method is called");
        System.out.println("onCreate method is called");
        //Toast.makeText(this, "onCreate method is called", Toast.LENGTH_SHORT).show();
    }
    protected void onStart() {
        super.onStart();
        //Log.d(tagname,"onStart method is called");
        Toast.makeText(this, "onStart method is called", Toast.LENGTH_SHORT).show();
    }
    @Override
    protected void onResume() {
        super.onResume();
        //Log.d(tagname,"onResume method is called");
        Toast.makeText(this, "onResume method is called", Toast.LENGTH_SHORT).show();
    }
    @Override
    protected void onPause() {
        super.onPause();
        //Log.d(tagname,"onPause method is called");
        Toast.makeText(this, "onPause method is called", Toast.LENGTH_SHORT).show();
    }
    @Override
    protected void onStop() {
        super.onStop();
        //Log.d(tagname,"onStop method is called");
        Toast.makeText(this, "onStop method is called", Toast.LENGTH_SHORT).show();
    }
    @Override
    protected void onDestroy() {
        super.onDestroy();
        //Log.d(tagname,"onDestroy method is called");
        Toast.makeText(this, "onDestroy method is called", Toast.LENGTH_SHORT).show();
    }
    @Override
    protected void onRestart() {
        super.onRestart();
        Log.d(tagname,"onRestart method is called");
        Toast.makeText(this, "onReStart method is called", Toast.LENGTH_SHORT).show();
    }
}