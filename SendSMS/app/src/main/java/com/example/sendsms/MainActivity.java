package com.example.sendsms;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;

import android.view.View;
import android.widget.EditText;
import android.net.Uri;
import android.os.Bundle;

public class MainActivity extends AppCompatActivity {
    EditText phone,msg;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        phone = findViewById(R.id.phone);
        msg = findViewById(R.id.message);
    }
    public void send_sms(View view){
    String phn = phone.getText().toString().trim();
    String m = msg.getText().toString();
    Intent intent = new Intent(Intent.ACTION_DIAL);
    intent.setData(Uri.parse("tel:" + phn));
//    intent.setData(Uri.parse("smsto:"+phn));
//    intent.putExtra("sms_body",m);
    startActivity(intent);


    }
}