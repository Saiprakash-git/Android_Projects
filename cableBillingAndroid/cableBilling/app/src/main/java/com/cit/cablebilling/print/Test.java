package com.cit.cablebilling.print;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Log;
import android.view.MenuItem;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import com.cit.cablebilling.BluetoothPrint;
import com.cit.cablebilling.R;
import com.cit.cablebilling.admin.Footer_Bill_Activity;
import com.cit.cablebilling.admin.Header_Bill_Activity;

public class Test extends AppCompatActivity {
    TextView title,value;
    Bundle titleBundle = new Bundle(),valueBundle = new Bundle();
    String titleString,valueString,printData,nextLine="\n";
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_empty);

        Toolbar toolbar = (Toolbar) findViewById(R.id.toolBar);
        setSupportActionBar(toolbar);

        if(getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        title=findViewById(R.id.titleTV);
        value= findViewById(R.id.valueTV);
        titleBundle=getIntent().getBundleExtra("title");
        valueBundle=getIntent().getBundleExtra("value");
        titleString = titleBundle.getString("RECEIPTNO")+nextLine;
        valueString= valueBundle.getString("RECEIPTNO")+nextLine;

        titleString+= titleBundle.getString("DT")+valueBundle.getString("DT")+nextLine;
        valueString+= titleBundle.getString("TM")+valueBundle.getString("TM")+nextLine;

        titleString+= titleBundle.getString("CUSTID")+nextLine;
        valueString+= valueBundle.getString("CUSTID")+nextLine;

        titleString+= titleBundle.getString("ADDRESS")+nextLine;
        valueString+= valueBundle.getString("ADDRESS")+nextLine;

        titleString+= titleBundle.getString("PHONENO")+nextLine;
        valueString+= valueBundle.getString("PHONENO")+nextLine;

        titleString+= titleBundle.getString("SBNO")+nextLine;
        valueString+= valueBundle.getString("SBNO")+nextLine;

        titleString+= titleBundle.getString("CNO")+nextLine;
        valueString+= valueBundle.getString("CNO")+nextLine;

        titleString+= titleBundle.getString("CAFNO")+nextLine;
        valueString+= valueBundle.getString("CAFNO")+nextLine;

        titleString+= titleBundle.getString("LASTBILLDATE")+nextLine;
        valueString+= valueBundle.getString("LASTBILLDATE")+nextLine;

        titleString+= titleBundle.getString("LASTPAIDAMT")+nextLine;
        valueString+= valueBundle.getString("LASTPAIDAMT")+nextLine;

        titleString+= titleBundle.getString("PREAMT")+nextLine;
        valueString+= valueBundle.getString("PREAMT")+nextLine;

        titleString+= titleBundle.getString("BASICPKG")+nextLine;
        valueString+= valueBundle.getString("BASICPKG")+nextLine;

        titleString+= titleBundle.getString("PKGID")+nextLine;
        valueString+= valueBundle.getString("PKGID")+nextLine;

        titleString+= titleBundle.getString("PKGCODE")+nextLine;
        valueString+= valueBundle.getString("PKGCODE")+nextLine;

        titleString+= titleBundle.getString("PKGPRICE")+nextLine;
        valueString+= valueBundle.getString("PKGPRICE")+nextLine;

        titleString+= titleBundle.getString("TAXOTHER")+nextLine;
        valueString+= valueBundle.getString("TAXOTHER")+nextLine;

        titleString+= titleBundle.getString("TOTDUE")+nextLine;
        valueString+= valueBundle.getString("TOTDUE")+nextLine;

        titleString+= titleBundle.getString("DISCOUNT")+nextLine;
        valueString+= valueBundle.getString("DISCOUNT")+nextLine;

        titleString+= titleBundle.getString("TOTALDUE")+nextLine;
        valueString+= valueBundle.getString("TOTALDUE")+nextLine;

        titleString+= titleBundle.getString("PAIDAMT")+nextLine;
        valueString+= valueBundle.getString("PAIDAMT")+nextLine;

        titleString+= titleBundle.getString("NXTREDT")+nextLine;
        valueString+= valueBundle.getString("NXTREDT")+nextLine;

        titleString+= titleBundle.getString("BALANCE")+nextLine;
        valueString+= valueBundle.getString("BALANCE")+nextLine;


        title.setText(titleString);
        value.setText(valueString);
        BluetoothPrint bluetoothPrint = new BluetoothPrint(this);
        findViewById(R.id.browseDevices).setOnClickListener(view -> {
            bluetoothPrint.browseBluetoothDevice();
        });
        SharedPreferences printOption = getSharedPreferences("printOption",MODE_PRIVATE);

        findViewById(R.id.print).setOnClickListener(view -> {

            SharedPreferences sp = getSharedPreferences("header",MODE_PRIVATE);
            String h=sp.getString("Sheader"," ");
            SharedPreferences sp2 = getSharedPreferences("footer",MODE_PRIVATE);
            String f=sp2.getString("Sfooter"," ");
            printData=h+"\n";
            printData+=titleBundle.getString("RECEIPTNO")+valueBundle.getString("RECEIPTNO")+nextLine;
            printData+=titleBundle.getString("DT")+valueBundle.getString("DT")+" ";
            printData+=titleBundle.getString("TM")+valueBundle.getString("TM")+nextLine;
            if(printOption.getBoolean("CUSTID",true))
                printData+=titleBundle.getString("CUSTID")+valueBundle.getString("CUSTID")+nextLine;
            printData+=titleBundle.getString("CUSTNAME")+valueBundle.getString("CUSTNAME")+nextLine;
            if(printOption.getBoolean("ADDRESS",true))
                printData+=titleBundle.getString("ADDRESS")+valueBundle.getString("ADDRESS")+nextLine;
            if(printOption.getBoolean("PHONENO",true))
                printData+=titleBundle.getString("PHONENO")+valueBundle.getString("PHONENO")+nextLine;
            if(printOption.getBoolean("SBNO",true))
            printData+=titleBundle.getString("SBNO")+valueBundle.getString("SBNO")+nextLine;
            if(printOption.getBoolean("CNO",true))
            printData+=titleBundle.getString("CNO")+valueBundle.getString("CNO")+nextLine;
            if(printOption.getBoolean("CAFNO",true))
            printData+=titleBundle.getString("CAFNO")+valueBundle.getString("CAFNO")+nextLine;
            if(printOption.getBoolean("LASTBILLDATE",true))
            printData+=titleBundle.getString("LASTBILLDATE")+valueBundle.getString("LASTBILLDATE")+nextLine;
            if(printOption.getBoolean("LASTPAIDAMT",true))
            printData+=titleBundle.getString("LASTPAIDAMT")+valueBundle.getString("LASTPAIDAMT")+nextLine;
            if(printOption.getBoolean("PREAMT",true))
            printData+=titleBundle.getString("PREAMT")+valueBundle.getString("PREAMT")+nextLine;
            if(printOption.getBoolean("BASICPKG",true))
            printData+=titleBundle.getString("BASICPKG")+valueBundle.getString("BASICPKG")+nextLine;
            if(printOption.getBoolean("PKGID",true))
            printData+=titleBundle.getString("PKGID")+valueBundle.getString("PKGID")+nextLine;
            if(printOption.getBoolean("PKGCODE",true))
            printData+=titleBundle.getString("PKGCODE")+valueBundle.getString("PKGCODE")+nextLine;
            if(printOption.getBoolean("PKGPRICE",true))
            printData+=titleBundle.getString("PKGPRICE")+valueBundle.getString("PKGPRICE")+nextLine;
            //if(printOption.getBoolean("EXTPRICE",true))
            printData+=titleBundle.getString("EXTPRICE")+valueBundle.getString("EXTPRICE")+nextLine;
            if(printOption.getBoolean("TAXOTHER",true))
            printData+=titleBundle.getString("TAXOTHER")+valueBundle.getString("TAXOTHER")+nextLine;
            if(printOption.getBoolean("TOTDUE",true))
                printData+=titleBundle.getString("TOTDUE")+valueBundle.getString("TOTDUE")+nextLine;
            if(printOption.getBoolean("DISCOUNT",true))
            printData+=titleBundle.getString("DISCOUNT")+valueBundle.getString("DISCOUNT")+nextLine;
            if(printOption.getBoolean("TOTALDUE",true))
            printData+=titleBundle.getString("TOTALDUE")+valueBundle.getString("TOTALDUE")+nextLine;
            if(printOption.getBoolean("PAIDAMT",true))
            printData+=titleBundle.getString("PAIDAMT")+valueBundle.getString("PAIDAMT")+nextLine;
            if(printOption.getBoolean("NXTREDT",true))
            printData+=titleBundle.getString("NXTREDT")+valueBundle.getString("NXTREDT")+nextLine;
            if(printOption.getBoolean("BALANCE",true))
            printData+=titleBundle.getString("BALANCE")+valueBundle.getString("BALANCE")+nextLine;
            printData+="\n"+f;
            SharedPreferences Reprint = getSharedPreferences("Reprint",MODE_PRIVATE);
            SharedPreferences.Editor edit =Reprint.edit();
            edit.putString("printData",printData);
            edit.putBoolean("reprint",true);
            edit.apply();
            if(!printData.isEmpty()) {
                reprint(bluetoothPrint,printData);
            }

        });

    }
    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        if(item.getItemId() == android.R.id.home)
            onBackPressed();
        return super.onOptionsItemSelected(item);
    }
    public  void reprint(BluetoothPrint bluetoothPrint,String printData){
        bluetoothPrint.printBluetooth(printData);

    }
}
