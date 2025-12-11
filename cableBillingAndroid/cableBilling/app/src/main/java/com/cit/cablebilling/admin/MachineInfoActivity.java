package com.cit.cablebilling.admin;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.EditText;
import android.widget.Toast;

import com.cit.cablebilling.MainActivity;
import com.cit.cablebilling.R;
import com.cit.cablebilling.user.UserMainActivity;

public class MachineInfoActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_machine_info);
        EditText deviceID,agentName,agentNumber;
        deviceID=findViewById(R.id.deviceID2);
        agentName=findViewById(R.id.agentName2);
        agentNumber=findViewById(R.id.agentNumber2);
        SharedPreferences mobileInfo = getSharedPreferences("mobileInfo", MODE_PRIVATE);
        deviceID.setText(mobileInfo.getString("deviceID",""));
        agentName.setText(mobileInfo.getString("agentName", ""));
        agentNumber.setText(mobileInfo.getString("agentNumber",""));

/*
        findViewById(R.id.save).setOnClickListener(v ->{
            String deviceIDString= deviceID.getText().toString();
            String agentNameString = agentName.getText().toString();
            String agentNumberString = agentNumber.getText().toString();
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
                AlertDialog.Builder builder=new AlertDialog.Builder(this);
                builder.setMessage("Do you want to change the device info");
                builder.setTitle("Alert!");
                builder.setPositiveButton("OK", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialogInterface, int i) {
                        SharedPreferences.Editor editor = mobileInfo.edit();
                        editor.putString("deviceID", deviceID.getText().toString().toUpperCase());
                        editor.putString("agentName", agentName.getText().toString().toUpperCase());
                        editor.putString("agentNumber",agentNumber.getText().toString().toUpperCase());
                        editor.apply();
                        Toast.makeText(getApplicationContext(), "device info has changed", Toast.LENGTH_SHORT).show();

                    }
                });
                builder.setNegativeButton("Cancel", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialogInterface, int i) {

                    }
                });
                AlertDialog alertDialog=builder.create();
                alertDialog.show();
            }
        });
*/
    }
}