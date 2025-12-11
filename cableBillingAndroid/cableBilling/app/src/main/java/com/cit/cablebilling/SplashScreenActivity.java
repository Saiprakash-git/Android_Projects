package com.cit.cablebilling;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Log;
import android.widget.EditText;
import android.widget.Toast;

import com.cit.cablebilling.admin.AdminMainActivity;
import com.cit.cablebilling.admin.UploadDownloadActivity;
import com.cit.cablebilling.user.UserMainActivity;

import java.io.BufferedInputStream;
import java.io.BufferedReader;
import java.io.Console;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;

public class SplashScreenActivity extends AppCompatActivity {
    private  EditText deviceID,agentName,agentNumber;
    private String deviceIDString,agentNameString,agentNumberString;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash_screen);


        //variables Initializing
        deviceID=findViewById(R.id.deviceID);
        agentName=findViewById(R.id.agentName);
        agentNumber=findViewById(R.id.agentNumber);

        //shared preference for mobile information
        SharedPreferences mobileInfo = getSharedPreferences("mobileInfo", MODE_PRIVATE);
        deviceID.setText(mobileInfo.getString("deviceID",""));
        agentName.setText(mobileInfo.getString("agentName", ""));
        agentNumber.setText(mobileInfo.getString("agentNumber",""));

        File folder = getExternalFilesDir("PC");
        File encryptedFile = new File(folder, "deviceDetails.txt");
        File tempStorageFile = new File(folder, "tempFile.txt");
        if (encryptedFile.exists()) {
            UploadDownloadActivity.writeTextData(tempStorageFile, "");
            FileEncryptorDecryptor.decryptFile(encryptedFile.getPath(), tempStorageFile.getPath(), UploadDownloadActivity.key, UploadDownloadActivity.iv);
            ArrayList ar = readfile(tempStorageFile);
            deviceID.setText(ar.get(0).toString());
            agentName.setText(ar.get(1).toString());
            agentNumber.setText(ar.get(2).toString());
            tempStorageFile.delete();
        }
        else{
            startActivity(new Intent(this, RegisterActivity.class));
            finish();
        }



        //making edit text disible
        if(!deviceID.getText().toString().equals("")){
            deviceID.setFocusable(false);
            deviceID.setClickable(false);
            deviceID.setFocusableInTouchMode(false);
            deviceID.setCursorVisible(false);

        }
        if(!agentName.getText().toString().equals("")){
            agentName.setFocusable(false);
            agentName.setClickable(false);
            agentName.setFocusableInTouchMode(false);
            agentName.setCursorVisible(false);
        }
        if(!agentNumber.getText().toString().equals("")){
            agentNumber.setFocusable(false);
            agentNumber.setClickable(false);
            agentNumber.setFocusableInTouchMode(false);
            agentNumber.setCursorVisible(false);
        }

        //start button event handling
        findViewById(R.id.start).setOnClickListener(v ->{
            deviceIDString= deviceID.getText().toString();
            agentNameString = agentName.getText().toString();
            agentNumberString = agentNumber.getText().toString();
            if(deviceIDString.equals("") || agentNameString.equals("") || agentNumberString.equals("")){
                if(deviceIDString.equals("") &&  agentNameString.equals("") && agentNumberString.equals(""))
                    Toast.makeText(this, "ENTER ALL THE FIELDS !!", Toast.LENGTH_SHORT).show();
                else if(deviceIDString.equals(""))
                    Toast.makeText(this, "ENTER DEVICE ID ", Toast.LENGTH_SHORT).show();
                else if(agentNameString.equals(""))
                    Toast.makeText(this, "ENTER AGENT NAME  ", Toast.LENGTH_SHORT).show();
                else if(agentNumberString.equals(""))
                    Toast.makeText(this, "ENTER AGENT NUMBER  ", Toast.LENGTH_SHORT).show();
            }
            else {
                SharedPreferences.Editor editor = mobileInfo.edit();
                editor.putString("deviceID", deviceID.getText().toString().toUpperCase());
                editor.putString("agentName", agentName.getText().toString().toUpperCase());
                editor.putString("agentNumber",agentNumber.getText().toString().toUpperCase());
                editor.apply();
                SharedPreferences login = getSharedPreferences("login",MODE_PRIVATE);
                if(login.getBoolean("admin",false))
                    startActivity(new Intent(this, AdminMainActivity.class));
                else if(login.getBoolean("user",false))
                    startActivity(new Intent(this, UserMainActivity.class));
                else
                    startActivity(new Intent(this, MainActivity.class));
                finish();
            }
        });
    }
    public static ArrayList readfile(File file){
        ArrayList ar = new ArrayList();
        BufferedReader bufferedReader;
        try {
            bufferedReader = new BufferedReader(new FileReader(file));
            String line;
            while ((line = bufferedReader.readLine()) != null) {
                ar.add(line);
            }
           return ar;
        } catch (IOException e) {
           return null;
        }
    }
}