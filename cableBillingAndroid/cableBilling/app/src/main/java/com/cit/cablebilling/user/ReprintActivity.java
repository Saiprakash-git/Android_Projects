package com.cit.cablebilling.user;

import androidx.appcompat.app.AppCompatActivity;

import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.os.Handler;
import android.widget.Toast;

import com.cit.cablebilling.BluetoothPrint;
import com.cit.cablebilling.R;
import com.cit.cablebilling.print.Test;

import java.io.UnsupportedEncodingException;

public class ReprintActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_reprint);
        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
                SharedPreferences Reprint = getSharedPreferences("Reprint",MODE_PRIVATE);
             //   if(Reprint.getBoolean("reprint",false)){
                    BluetoothPrint bluetoothPrint = new BluetoothPrint(ReprintActivity.this);
                    Test test=new Test();
                    test.reprint(bluetoothPrint,Reprint.getString("printData",""));
                    SharedPreferences.Editor edit =Reprint.edit();
                    edit.putBoolean("reprint",false);
                    edit.apply();
               /* }
                else{
                    Toast.makeText(ReprintActivity.this, "Reprint already completed", Toast.LENGTH_SHORT).show();
                }*/
            }
        }, 5000);

    }





}



