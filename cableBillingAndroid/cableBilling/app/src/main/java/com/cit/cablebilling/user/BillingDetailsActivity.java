package com.cit.cablebilling.user;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import android.app.DatePickerDialog;
import android.app.Dialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.AutoCompleteTextView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ScrollView;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import com.cit.cablebilling.R;
import com.cit.cablebilling.database.BranchCode;
import com.cit.cablebilling.database.CustomerAccountDB;
import com.cit.cablebilling.database.PackageDB;
import com.cit.cablebilling.database.TransactionDB;
import com.cit.cablebilling.print.Test;
import com.google.android.material.textfield.MaterialAutoCompleteTextView;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.Locale;


public class BillingDetailsActivity extends AppCompatActivity {
    private AutoCompleteTextView autoCompleteTextView;
    private EditText customerID,customerName,customerNumber,customerCreatedDate,CustomerAddress,Date,pkgCode,branchCodeSpinner,nextRenewaldateET,
            pkgID,pkgPrice,previousBalanceET,monthlyCharger,extraPrice,paidAmount,gst,doorNo,cardNo,aadharrNo,stbNo,cafNo,PackageType,depositAmountET,discountET;
    private String customerIDString,customerNameString,customerCreatedDateString,CustomerAddressString,BranchCodeString,
            customerNumberString,doorNumberString,cardNoString,aadharrNoString,stbNoString,cafNoString,pkgNameString,pkgCodeString,pkgIDString,custID;
    private Spinner pkgName,selectGST;
    private float PKGPriceFloat,gstAmountFloat,previousBalanceFloat,monthlyChargerFloat,extraPriceFloat,paidAmountFloat,currentBalanceFloat,gstFloat,depositAmountFloat,discountFloat;
    private com.cit.cablebilling.database.BranchCode BranchCode;
    private Button currentBalance;
    private PackageDB packageDB = new PackageDB(this);
    private ArrayList<String> branch_code_AL,package_name_AL,auto_AL;
    private ArrayList<Integer> gst_AL;

    private  ArrayAdapter<String> branch_code_adapter,package_name_adapter,gst_adapter,auto_adapter;

    private int swap_index,swap_variableInt,get_variableInt;
    private String swap_variable,get_variable , packageTypeString;
    private CustomerAccountDB CustomerAccountDB = new CustomerAccountDB(this);
    private ScrollView scrollView;

    private Cursor cursor;

    private TransactionDB  transactionDB ;
    private TextView TId, TName, TAddress, TPhoneNum, TCurrentBalance;
    private float  current_balance;
    private String deviceID,cust_id,cust_name;
    private  long RepNum;
    private CustomerAccountDB db;
    private Bundle title = new Bundle();
    private Bundle value = new Bundle();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_billing_details);
        db = new CustomerAccountDB(this);
        autoCompleteTextView=findViewById(R.id.custIDAutoCompleted);
        branchCodeSpinner  = findViewById(R.id.spinner);
        customerID=findViewById(R.id.customerID);
        customerName=findViewById(R.id.customerName);
        customerNumber=findViewById(R.id.customerNumber);
        doorNo = findViewById(R.id.doorNo);
        CustomerAddress = findViewById(R.id.customerAddress);
        cardNo= findViewById(R.id.cardNo);
        aadharrNo=  findViewById(R.id.aadharrNo);
        stbNo= findViewById(R.id.stb_no);
        cafNo = findViewById(R.id.cafNo);
        customerCreatedDate = findViewById(R.id.customerCreatedDate);
        pkgCode  = findViewById(R.id.pkgCode);
        pkgID = findViewById(R.id.pkgID);
        pkgPrice = findViewById(R.id.pkgPrice);
        pkgName = findViewById(R.id.pkgName);
        Date = findViewById(R.id.customerCreatedDate);
        monthlyCharger = findViewById(R.id.monthlyCharge);
        extraPrice = findViewById(R.id.extraPrice);
        selectGST = findViewById(R.id.selectGST);
        gst=findViewById(R.id.gst);
        paidAmount = findViewById(R.id.paidAmount);
        PackageType=findViewById(R.id.packageType1);
        currentBalance = findViewById(R.id.currentBalance);
        scrollView = findViewById(R.id.scrollView);
        scrollView.setVisibility(View.INVISIBLE);
        depositAmountET = findViewById(R.id.depositAmount);
        nextRenewaldateET=findViewById(R.id.customerNextRenewalDate);
        discountET=findViewById(R.id.discountET);
        previousBalanceET=findViewById(R.id.previousBalance);
        discountET.setText("0");
        nextRenewaldateET.setOnClickListener(v->{
            final Calendar calendar = Calendar.getInstance();
            int year = calendar.get(Calendar.YEAR);
            int month = calendar.get(Calendar.MONTH);
            int day = calendar.get(Calendar.DAY_OF_MONTH);

            DatePickerDialog datePickerDialog = new DatePickerDialog(
                    this,
                    (view, year1, month1, dayOfMonth) -> {
                        String date = String.format(Locale.ENGLISH,"%02d/%02d/%04d", dayOfMonth, month1 + 1,year1 );
                        nextRenewaldateET.setText(date);
                    },
                    year, month, day);

            datePickerDialog.show();
        });

        try{
            BranchCode = new BranchCode(this);
            branch_code_AL = BranchCode.returnBranch();

            package_name_AL=  packageDB.getPackName();
            if(package_name_AL.size()>0)
            {
                package_name_adapter = new ArrayAdapter(this, android.R.layout.simple_spinner_item,package_name_AL);
                pkgName.setAdapter(package_name_adapter);
            }
            gst_AL = new ArrayList<>();
            gst_AL.add(0);
            gst_AL.add(5);
            gst_AL.add(12);
            gst_AL.add(18);
            gst_AL.add(28);
            gst_adapter = new ArrayAdapter(this, android.R.layout.simple_spinner_item, gst_AL);
            selectGST.setAdapter(gst_adapter);
            pkgName.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
                @Override
                public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                    pkgNameString = pkgName.getSelectedItem().toString();
                    cursor =  packageDB.getPkgDetails(pkgNameString);
                    if (cursor != null && cursor.moveToFirst()) {
                        pkgCode.setText(cursor.getString(2));
                        pkgID.setText(cursor.getString(0));
                        pkgPrice.setText(cursor.getString(3));
                        PackageType.setText(cursor.getString(4));
                        try{
                            gstFloat = Integer.parseInt(selectGST.getSelectedItem().toString());
                            PKGPriceFloat = Float.parseFloat(pkgPrice.getText().toString());
                            gstAmountFloat = (float) ((gstFloat*PKGPriceFloat)/100);
                            //  String gstAmt = String.valueOf(gstAmount);
                            gst.setText(""+gstAmountFloat);
                            //currentBalAmt();
                        }
                        catch (Exception exception){
                            Toast.makeText(BillingDetailsActivity.this, ""+exception, Toast.LENGTH_SHORT).show();
                        }
                    }
                }
                @Override
                public void onNothingSelected(AdapterView<?> parent) {
                }
            });

            autoCompleteTextView.findViewById(R.id.custIDAutoCompleted);
            String branchCode=getIntent().getStringExtra("branchCode");
            auto_AL = CustomerAccountDB.getAllCusId(this,branchCode);
            if(auto_AL.size()>0){
                auto_adapter= new ArrayAdapter<>(this, androidx.appcompat.R.layout.support_simple_spinner_dropdown_item,auto_AL);
                autoCompleteTextView.setAdapter(auto_adapter);
            }

            findViewById(R.id.getCustomerDetails).setOnClickListener(v ->{
                custID = autoCompleteTextView.getText().toString();
                if(custID.equals("")){
                    Toast.makeText(this, "Enter Customer ID", Toast.LENGTH_SHORT).show();
                }
                else{
                    cursor = CustomerAccountDB.getCustomerDetails(custID);
                    if(cursor.getCount()>0) {
                        scrollView.setVisibility(View.VISIBLE);
                         branchCodeSpinner.setText(cursor.getString(1));
                        customerID.setText(cursor.getString(2));
                        customerName.setText(cursor.getString(3));
                        customerNumber.setText(cursor.getString(4));
                        doorNo.setText(cursor.getString(5));
                        CustomerAddress.setText(cursor.getString(7));
                        cardNo.setText(cursor.getString(6));
                        aadharrNo.setText(cursor.getString(8));
                        stbNo.setText(cursor.getString(9));
                        cafNo.setText(cursor.getString(10));
                        customerCreatedDate.setText(cursor.getString(11));
                        pkgCode.setText(cursor.getString(13));
                        pkgID.setText(cursor.getString(14));
                        previousBalanceET.setText(cursor.getString(16));
                        pkgPrice.setText(cursor.getString(5));
                        get_variable = cursor.getString(12);
                        currentBalance.setText(""+cursor.getFloat(22));
                        swap_index = package_name_AL.indexOf(get_variable);
                        if(swap_index !=-1)
                        {
                            swap_variable = package_name_AL.get(0);
                            package_name_AL.set(0, get_variable);
                            package_name_AL.set(swap_index, swap_variable);
                            package_name_adapter.notifyDataSetChanged();
                            pkgName.setAdapter(package_name_adapter);
                        }
                        else{
                            Toast.makeText(this, "Selected PackageNamee is not existed ", Toast.LENGTH_SHORT).show();
                        }

                        monthlyCharger.setText(cursor.getString(17));
                        extraPrice.setText(cursor.getString(18));

                        get_variableInt = cursor.getInt(19);
                        swap_index = gst_AL.indexOf(get_variableInt);
                        if(swap_index !=-1)
                        {
                            swap_variableInt = gst_AL.get(0);
                            gst_AL.set(0, get_variableInt);
                            gst_AL.set(swap_index, swap_variableInt);
                            gst_adapter.notifyDataSetChanged();
                            selectGST.setAdapter(gst_adapter);
                        }
                        else{
                            Toast.makeText(this, "Selected Gst is not existed ", Toast.LENGTH_SHORT).show();
                        }
                        gst.setText(cursor.getString(20));
                        paidAmount.setText(cursor.getString(21));
                        currentBalance.setText(cursor.getString(22));
                        nextRenewaldateET.setText(cursor.getString(24));
                    }
                    else{
                        Toast.makeText(this, "Customer ID not there ", Toast.LENGTH_SHORT).show();
                    }
                }
            });

        }
        catch (Exception ex){
            Toast.makeText(this, ""+ex, Toast.LENGTH_SHORT).show();
            Log.e("error2",""+ex);
        }
       /* currentBalance.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                currentBalAmt();
            }
        });*/
        selectGST.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                try{
                    gstFloat = Integer.parseInt(selectGST.getSelectedItem().toString());
                    float PKGPriceFloat = Float.parseFloat(pkgPrice.getText().toString());
                    float gstAmountFloat = (float) ((gstFloat*PKGPriceFloat)/100);gst.setText(""+gstAmountFloat);
                    //currentBalAmt();
                }
                catch (Exception exception){
                    Toast.makeText(getApplicationContext(), ""+exception, Toast.LENGTH_SHORT).show();
                }
            }
            @Override
            public void onNothingSelected(AdapterView<?> parent) {

            }
        });

        findViewById(R.id.deposit).setOnClickListener( v ->{
            if(monthlyCharger.getText().toString().equals("")){
                monthlyChargerFloat=0;
            }
            else
                monthlyChargerFloat=Float.parseFloat(monthlyCharger.getText().toString());

            cursor = CustomerAccountDB.getCustomerDetails(custID);
            if(cursor.getCount()==0){
                Toast.makeText(BillingDetailsActivity.this, "Customer with "+autoCompleteTextView.getText().toString() +" ID is not existed", Toast.LENGTH_SHORT).show();
            }
            else{
                transactionDB = new TransactionDB(this);
                if(depositAmountET.getText().toString().equals(""))
                    depositAmountFloat=0f;
                else
                    depositAmountFloat= Float.parseFloat(depositAmountET.getText().toString());
                if(extraPrice.getText().toString().equals(""))
                     extraPriceFloat = 0;
                else
                    extraPriceFloat= Float.parseFloat(extraPrice.getText().toString());
                if(gst.getText().toString().equals(""))
                    gstAmountFloat=0;
                else
                    gstAmountFloat= Float.parseFloat(gst.getText().toString());
                PKGPriceFloat=Float.parseFloat(pkgPrice.getText().toString());

                RepNum =genReceiptNo();
                cust_id= customerID.getText().toString();
                current_balance=cursor.getFloat(22);
                String current_time =new SimpleDateFormat("hh:mm:ss a", Locale.ENGLISH).format(new Date());
                String current_date =new SimpleDateFormat("dd/MM/yyyy", Locale.ENGLISH).format(new Date());
                String lastBillDate=cursor.getString(25);
                String lastPaidAmount=cursor.getString(21);
                String previousRenewalDate;
                String nextRenewalDate;
                if(cursor.getString(24).equals(nextRenewaldateET.getText().toString())){
                    nextRenewalDate=cursor.getString(24);
                    current_balance-=depositAmountFloat;
                }
                else{
                    previousRenewalDate=cursor.getString(24);
                    Calendar calendar = Calendar.getInstance();
                    SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
                    try {
                        calendar.setTime(dateFormat.parse(previousRenewalDate));
                    } catch (ParseException e) {
                        throw new RuntimeException(e);
                    }
                    if(!PackageType.getText().toString().equals("MONTHLY")){
                        int daysForNextRenewal=Integer.parseInt(PackageType.getText().toString());
                        calendar.add(Calendar.DAY_OF_MONTH,daysForNextRenewal);
                        Date date = calendar.getTime();
                        nextRenewalDate = dateFormat.format(date);
                    }
                    else{
                        calendar.add(Calendar.MONTH,1);
                        Date date = calendar.getTime();
                        nextRenewalDate = dateFormat.format(date);
                    }
                    current_balance=current_balance+monthlyChargerFloat + extraPriceFloat + gstAmountFloat + PKGPriceFloat-depositAmountFloat;
                }
                if(discountET.getText().toString().equals("")){
                    discountFloat=0;
                }
                else{
                    discountFloat=Float.parseFloat(discountET.getText().toString());
                }
                if(transactionDB.insertReceiptRecord(cust_id,RepNum,current_time,depositAmountFloat,current_balance,discountET.getText().toString()))
                {
                    if(nextRenewalDate.equals(nextRenewaldateET.getText().toString()))
                    {
                        if(db.UpdateCurrentBalance(autoCompleteTextView.getText().toString(),current_balance,nextRenewalDate,pkgName.getSelectedItem().toString(),pkgCode.getText().toString(),pkgID.getText().toString(),Float.parseFloat(pkgPrice.getText().toString()),PackageType.getText().toString(),depositAmountFloat,current_date))
                        {
                            Toast.makeText(this, "Payment Successful ", Toast.LENGTH_SHORT).show();
                            Intent intent = new Intent(this, Test.class);
//_______________________________________________________1234567890123456
                            title.putString("RECEIPTNO","RECEIPT NO      ");
                            //1234567890
//
                            value.putString("RECEIPTNO",": "+RepNum);
                            //1234567890
                            title.putString("DT","DT");
                            value.putString("DT",": "+current_date+" ");
                            //1234567890
                            title.putString("TM","TM");
                            value.putString("TM",": "+current_time);
                            //1234567890
                            title.putString("CUSTID","CUST ID         ");
                            value.putString("CUSTID",": "+cust_id);
                            //1234567890
                            title.putString("CUSTNAME","CUST NAME       ");
                            value.putString("CUSTNAME",": "+cursor.getString(3));
                            //1234567890
                            title.putString("ADDRESS","ADDRESS         ");
                            value.putString("ADDRESS",": "+cursor.getString(7));
                            //1234567890
                            title.putString("PHONENO","PHONE NO        ");
                            value.putString("PHONENO",": "+cursor.getString(4));
                            //1234567890
                            title.putString("SBNO","SB NO           ");
                            value.putString("SBNO",": "+cursor.getString(9));
                            //1234567890
                            title.putString("CNO","C. NO           ");
                            value.putString("CNO",": "+123);
//                                                   1234567890
                            title.putString("CAFNO","CAF NO          ");
                            value.putString("CAFNO",": "+cursor.getString(10));

//__________________________________________________________1234567890123456
                            title.putString("LASTBILLDATE","LAST BILL       ");
                            value.putString("LASTBILLDATE",": "+lastBillDate);
//_________________________________________________________1234567890123456
                            title.putString("LASTPAIDAMT","LAST PAID       ");
                            value.putString("LASTPAIDAMT",": "+lastPaidAmount);
//_________________________________________________________1234567890123456
                            title.putString("PREAMT","PREV BAL        ");
                            value.putString("PREAMT",": "+cursor.getString(16));

//______________________________________________________1234567890123456
                            title.putString("BASICPKG","PKG TYPE        ");
                            value.putString("BASICPKG",": "+cursor.getString(12));
//                                           1234567890
                            title.putString("PKGID","PKG ID          ");
                            value.putString("PKGID",": "+cursor.getString(14));
//                                             1234567890
                            title.putString("PKGCODE","PKG CODE        ");
                            value.putString("PKGCODE",": "+cursor.getString(13));
//                                              1234567890
                            title.putString("PKGPRICE","PKG PRICE       ");
                            value.putString("PKGPRICE",": "+cursor.getString(15));
//                                              1234567890
                            title.putString("EXTPRICE","EXT PRICE       ");
                            value.putString("EXTPRICE",": "+cursor.getString(18));
//______________________________________________________1234567890123456
                            int selectedGstLengthCount=selectGST.getSelectedItem().toString().length();
                            if(selectedGstLengthCount==1){
//__________________________________________________________1234567890123456
                                title.putString("TAXOTHER","TAX / OTH "+selectGST.getSelectedItem().toString()+"%    ");
                            }
                            else
//__________________________________________________________1234567890123456
                                title.putString("TAXOTHER","TAX / OTH "+selectGST.getSelectedItem().toString()+"%   ");
                            value.putString("TAXOTHER",": "+gstAmountFloat);
//                                            1234567890
                            title.putString("TOTDUE","TOT DUE         ");
                            value.putString("TOTDUE",": "+(current_balance+depositAmountFloat));
//                                              1234567890
                            title.putString("DISCOUNT","DISCOUNT        ");
                            value.putString("DISCOUNT",": "+discountFloat);
//                                              1234567890
                            title.putString("TOTALDUE","TOTAL DUE       ");
                            value.putString("TOTALDUE",": "+(current_balance+depositAmountFloat-discountFloat));
//                                             1234567890
                            title.putString("PAIDAMT","PAID AMT        ");
                            value.putString("PAIDAMT",": "+depositAmountFloat);
//                                             1234567890
                            title.putString("NXTREDT","NXT RE DT       ");
                            value.putString("NXTREDT",": "+nextRenewalDate);
//_____________________________________________________1234567890123456
                            title.putString("BALANCE","BALANCE         ");
                            value.putString("BALANCE",": "+current_balance);

                            intent.putExtra("value",value);
                            intent.putExtra("title",title);
                            startActivity(intent);
                        }
                        else{
                            Toast.makeText(this, "Update Customer failed", Toast.LENGTH_SHORT).show();
                    }
                    }
                    else{
                        Toast.makeText(this, "Renewal Date Mismatch", Toast.LENGTH_SHORT).show();
                        Toast.makeText(this, "Next Renewal Date : "+nextRenewalDate, Toast.LENGTH_SHORT).show();
                    }

                }
                else
                {
                        Toast.makeText(this, "Transaction Failed", Toast.LENGTH_SHORT).show();
                }
            }
        });
}
    private long genReceiptNo(){

        transactionDB = new TransactionDB(this);
        final Calendar calendar = Calendar.getInstance();
        String year = String.valueOf(calendar.get(Calendar.YEAR)).substring(2);
        Log.d("year",year);
        String month = String.valueOf(calendar.get(Calendar.MONTH)+1);
        String dayOfMonth = String.valueOf(calendar.get(Calendar.DAY_OF_MONTH));
        // String RepNo = year;
        String date  = year;
        if(month.length()==1){
            date+="0"+month;
        }
        else{
            date+=month;
        }
        if(dayOfMonth.length()==1){
            date+="0"+dayOfMonth;
        }
        else{
            date+=dayOfMonth;
        }

        SharedPreferences mobileInfo = getSharedPreferences("mobileInfo", MODE_PRIVATE);
        StringBuilder deviceId = new StringBuilder(mobileInfo.getString("deviceID", ""));

        int deviceIdLength = deviceId.length();

        for (int i = 0; i < (3 - deviceIdLength); i++) {
            deviceId.insert(0, "0");
        }


        long count =transactionDB.getLastReceiptNumber() + 1;
        Toast.makeText(this, ""+count, Toast.LENGTH_SHORT).show();



        //Toast.makeText(context, count+"", Toast.LENGTH_SHORT).show();

        StringBuilder receiptCount = new StringBuilder(count + "");
        int receiptCountLength = receiptCount.length();
        for (int i = 0; i < (4 - receiptCountLength); i++) {
            receiptCount.insert(0, "0");
        }
        Toast.makeText(this, ""+receiptCount, Toast.LENGTH_SHORT).show();
        return Long.parseLong(date+deviceId+receiptCount);
    }
}

/*
* package com.cit.cablebilling.user;

import androidx.appcompat.app.AppCompatActivity;

import android.app.Dialog;
import android.content.Intent;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import com.cit.cablebilling.R;
import com.cit.cablebilling.database.CustomerAccountDB;
import com.cit.cablebilling.database.TransactionDB;
import com.cit.cablebilling.print.Test;
import com.google.android.material.textfield.MaterialAutoCompleteTextView;

import java.text.SimpleDateFormat;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;

public class BillingDetailsActivity extends AppCompatActivity {

    private EditText depositAmountET;
    private TextView TId, TName, TAddress, TPhoneNum, TCurrentBalance;
    private float depositAmountFloat , current_balance;
    private String cust_id,cust_name;
    private  long RepNum;
    private TransactionDB  transactionDB ;
    private CustomerAccountDB db;
    private  MaterialAutoCompleteTextView autoCompleteTextView;
    private Bundle title = new Bundle();
    private Bundle value = new Bundle();
    private Cursor cursor;
    private int deviceIDInt;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_billing_details);
        autoCompleteTextView =findViewById(R.id.AutoCompleteForCusId);
        String branchCode=getIntent().getStringExtra("branchCode");
        db = new CustomerAccountDB(this);
        ArrayList<String>  arrayList=db.getAllCusId(this,branchCode);
        ArrayAdapter<String> arrayAdapter=new ArrayAdapter<>(this, android.R.layout.simple_list_item_1,arrayList);
        autoCompleteTextView.setAdapter(arrayAdapter);


        Calendar calendar = Calendar.getInstance();
        String year = String.valueOf(calendar.get(Calendar.YEAR)).substring(2);
        TId=findViewById(R.id.CustIdTextview);
        TName=findViewById(R.id.CustNameTextview);
        TAddress=findViewById(R.id.CustAddressTextView);
        TPhoneNum=findViewById(R.id.CustphoneNumTextview);
        TCurrentBalance = findViewById(R.id.CustCurBalTextview);
        depositAmountET = findViewById(R.id.depositAmount);
        findViewById(R.id.getAccDetails).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                cursor = db.getCustomerDetails(autoCompleteTextView.getText().toString());
                if(cursor.getCount()==0){
                    Toast.makeText(BillingDetailsActivity.this, "Customer with "+autoCompleteTextView.getText().toString() +" ID is not existed", Toast.LENGTH_SHORT).show();
                }
                else{
                    TId.setText(String.valueOf(cursor.getString(2)));
                    TName.setText(String.valueOf(cursor.getString(3)));
                    TAddress.setText(String.valueOf(cursor.getString(7)));
                    TPhoneNum.setText(String.valueOf(cursor.getString(4)));
                    current_balance =cursor.getFloat(22);
                    TCurrentBalance.setText(String.valueOf(current_balance));
                    depositAmountET.setText(""+0);
                }

            }
        });
        findViewById(R.id.deposit).setOnClickListener( v ->{
            if(cursor.getCount()==0){
                Toast.makeText(BillingDetailsActivity.this, "Customer with "+autoCompleteTextView.getText().toString() +" ID is not existed", Toast.LENGTH_SHORT).show();
            }
            else{
                transactionDB = new TransactionDB(this);
                depositAmountFloat= Float.parseFloat(depositAmountET.getText().toString());
                RepNum =genReceiptNo();
                cust_id= TId.getText().toString();
                current_balance+=depositAmountFloat;
                String current_time =new SimpleDateFormat("hh:mm:ss a").format(new Date());
                String current_date =new SimpleDateFormat("dd/MM/yyyy").format(new Date());

                if(transactionDB.insertReceiptRecord(cust_id,RepNum,current_date,current_time,depositAmountFloat,current_balance)){
                    if(db.UpdateCurrentBalance(autoCompleteTextView.getText().toString(),current_balance)){

                        Toast.makeText(this, "Payment Successful ", Toast.LENGTH_SHORT).show();
                        Intent intent = new Intent(this, Test.class);
                        title.putString("RECEIPTNO","RECEIPT NO      ");
                        //1234567890
//
                        value.putString("RECEIPTNO",": "+RepNum);
                        //1234567890
                        title.putString("DT","DT");
                        value.putString("DT",": "+current_date+" ");
                        //1234567890
                        title.putString("TM","TM");
                        value.putString("TM",": "+current_time);
                        //1234567890
                        title.putString("CUSTID","CUST ID         ");
                        value.putString("CUSTID",": "+cust_id);
                        //1234567890
                        title.putString("CUSTNAME","CUST NAME       ");
                        value.putString("CUSTNAME",": "+cursor.getString(3));
                        //1234567890
                        title.putString("ADDRESS","ADDRESS         ");
                        value.putString("ADDRESS",": "+cursor.getString(7));
                        //1234567890
                        title.putString("PHONENO","PHONE NO        ");
                        value.putString("PHONENO",": "+cursor.getString(4));
                        //1234567890
                        title.putString("SBNO","SB NO           ");
                        value.putString("SBNO",": "+cursor.getString(9));
                        //1234567890
                        title.putString("CNO","C. NO           ");
                        value.putString("CNO",": "+123);
//                                           1234567890
                        title.putString("CAFNO","CAF NO          ");
                        value.putString("CAFNO",": "+cursor.getString(10));
//                                              1234567890
                        title.putString("BASICPKG","BASIC PKG       ");
                        value.putString("BASICPKG",": "+123);
//                                           1234567890
                        title.putString("PKGID","PKG ID          ");
                        value.putString("PKGID",": "+123);
//                                             1234567890
                        title.putString("PKGCODE","PKG CODE        ");
                        value.putString("PKGCODE",": "+123);
//                                              1234567890
                        title.putString("PKGPRICE","PKG PRICE       ");
                        value.putString("PKGPRICE",": "+123);
//                                              1234567890
                        title.putString("EXTPRICE","EXT PRICE       ");
                        value.putString("EXTPRICE",": "+123);
//                                              1234567890
                        title.putString("TAXOTHER","TAX / OTH       ");
                        value.putString("TAXOTHER",": "+123);
//                                            1234567890
                        title.putString("TOTDUE","TOT DUE         ");
                        value.putString("TOTDUE",": "+123);
//                                              1234567890
                        title.putString("DISCOUNT","DISCOUNT        ");
                        value.putString("DISCOUNT",": "+123);
//                                              1234567890
                        title.putString("TOTALDUE","TOTAL DUE       ");
                        value.putString("TOTALDUE",": "+123);
//                                             1234567890
                        title.putString("PAIDAMT","PAID AMT        ");
                        value.putString("PAIDAMT",": "+depositAmountFloat);
//                                             1234567890
                        title.putString("NXTREDT","NXT RE DT       ");
                        value.putString("NXTREDT",": "+123);
//                                             1234567890
                        title.putString("BALANCE","BALANCE         ");
                        value.putString("BALANCE",": "+123);

                        intent.putExtra("title",title);
                        intent.putExtra("value",value);
                        startActivity(intent);
                    }
                }
                else{
                    Toast.makeText(this, "Payment failed", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }
    private long genReceiptNo(){

        transactionDB = new TransactionDB(this);
        final Calendar calendar = Calendar.getInstance();
        String year = String.valueOf(calendar.get(Calendar.YEAR)).substring(2);
        Log.d("year",year);
        String month = String.valueOf(calendar.get(Calendar.MONTH)+1);
        String dayOfMonth = String.valueOf(calendar.get(Calendar.DAY_OF_MONTH));
        // String RepNo = year;
        String date  = year;
        if(month.length()==1){
            date+="0"+month;
        }
        else{
            date+=month;
        }
        if(dayOfMonth.length()==1){
            date+="0"+dayOfMonth;
        }
        else{
            date+=dayOfMonth;
        }

        SharedPreferences mobileInfo = getSharedPreferences("mobileInfo", MODE_PRIVATE);
        StringBuilder deviceId = new StringBuilder(mobileInfo.getString("deviceID", ""));

        int deviceIdLength = deviceId.length();

        for (int i = 0; i < (3 - deviceIdLength); i++) {
            deviceId.insert(0, "0");
        }


        long count =transactionDB.getLastReceiptNumber() + 1;

        //Toast.makeText(context, count+"", Toast.LENGTH_SHORT).show();

        StringBuilder receiptCount = new StringBuilder(count + "");

        int receiptCountLength = receiptCount.length();
        for (int i = 0; i < (4 - receiptCountLength); i++) {
            receiptCount.insert(0, "0");
        }

        return Long.parseLong(date+deviceId+receiptCount);
    }
}

*
* */

