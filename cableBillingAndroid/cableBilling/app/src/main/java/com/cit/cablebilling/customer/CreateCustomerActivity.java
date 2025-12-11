
package com.cit.cablebilling.customer;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import android.app.DatePickerDialog;
import android.database.Cursor;
import android.os.Bundle;
import android.util.Log;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import com.cit.cablebilling.R;
import com.cit.cablebilling.admin.PackageManager;
import com.cit.cablebilling.database.BranchCode;
import com.cit.cablebilling.database.CustomerAccountDB;
import com.cit.cablebilling.database.PackageDB;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;

public class CreateCustomerActivity extends AppCompatActivity {
   private EditText customerID,customerName,customerNumber,customerCreatedDate,CustomerAddress,Date,pkgCode,pkgID,pkgPrice,previousBalance,monthlyCharger,extraPrice,paidAmount,gst,doorNo,cardNo,aadharrNo,stbNo,cafNo;
    private String customerIDString,customerNameString,customerCreatedDateString,CustomerAddressString,BranchCodeString,customerNumberString,doorNumberString,cardNoString,aadharrNoString,stbNoString,cafNoString,pkgNameString,pkgCodeString,pkgIDString,packageTypeString;
    private Spinner spinner,pkgName,selectGST;
    private float PKGPriceFloat,gstAmountFloat,previousBalanceFloat,monthlyChargerFloat,extraPriceFloat,paidAmountFloat,currentBalanceFloat,gstFloat;

    private   PackageDB packageDB = new PackageDB(this);
    private Button currentBalance;
    private  BranchCode branchCode;
    private EditText packageType;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_create_customer);

        Toolbar toolbar = (Toolbar) findViewById(R.id.toolBar);
        setSupportActionBar(toolbar);

        if(getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        spinner  = findViewById(R.id.spinner);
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
        previousBalance = findViewById(R.id.previousBalance);
        monthlyCharger = findViewById(R.id.monthlyCharge);
        extraPrice = findViewById(R.id.extraPrice);
        selectGST = findViewById(R.id.selectGST);
        gst=findViewById(R.id.gst);
        paidAmount = findViewById(R.id.paidAmount);
        currentBalance = findViewById(R.id.currentBalance);
        packageType = findViewById(R.id.packageType);


        previousBalance.setText(""+0);
        monthlyCharger.setText(""+0);
        extraPrice.setText(""+0);
        paidAmount.setText(""+0);


         branchCode = new BranchCode(this);
        ArrayList<String> branchCodeData = branchCode.returnBranch();
        if(branchCodeData.size()>0) {
            ArrayAdapter<String> adapter = new ArrayAdapter(this, android.R.layout.simple_spinner_item, branchCodeData);
            spinner.setAdapter(adapter);
        }


        ArrayList<String> packageNameData =  packageDB.getPackName();
        if(packageNameData.size()>0)
        {
            ArrayAdapter<String> adapter = new ArrayAdapter(this, android.R.layout.simple_spinner_item,packageNameData);
            pkgName.setAdapter(adapter);
        }

        ArrayList<Integer>  gstPer = new ArrayList<>();
        gstPer.add(0);
        gstPer.add(5);
        gstPer.add(12);
        gstPer.add(18);
        gstPer.add(28);
        ArrayAdapter<Integer> adapter = new ArrayAdapter(this, android.R.layout.simple_spinner_item, gstPer);
        selectGST.setAdapter(adapter);
        pkgName.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                pkgNameString = pkgName.getSelectedItem().toString();
                Cursor cursor =  packageDB.getPkgDetails(pkgNameString);
                if (cursor != null && cursor.moveToFirst()) {
                    pkgCode.setText(cursor.getString(2));
                    pkgID.setText(cursor.getString(0));
                    pkgPrice.setText(cursor.getString(3));
                    packageType.setText(cursor.getString(4));

                    try{
                        gstFloat = Integer.parseInt(selectGST.getSelectedItem().toString());
                         PKGPriceFloat = Float.parseFloat(pkgPrice.getText().toString());
                        gstAmountFloat = (float) ((gstFloat*PKGPriceFloat)/100);
                        //  String gstAmt = String.valueOf(gstAmount);
                        gst.setText(""+gstAmountFloat);
                        currentBalAmt();
                    }
                    catch (Exception exception){
                        Toast.makeText(CreateCustomerActivity.this, ""+exception, Toast.LENGTH_SHORT).show();
                    }
                }
            }
            @Override
            public void onNothingSelected(AdapterView<?> parent) {
            }
        });


        selectGST.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                try{
                    gstFloat = Integer.parseInt(selectGST.getSelectedItem().toString());
                    float PKGPriceFloat = Float.parseFloat(pkgPrice.getText().toString());
                    float gstAmountFloat = (float) ((gstFloat*PKGPriceFloat)/100);gst.setText(""+gstAmountFloat);
                    currentBalAmt();
                }
                catch (Exception exception){
                    Toast.makeText(CreateCustomerActivity.this, ""+exception, Toast.LENGTH_SHORT).show();

                }
            }
            @Override
            public void onNothingSelected(AdapterView<?> parent) {

            }
        });


        Date.setOnClickListener(v ->{
            final Calendar calendar = Calendar.getInstance();
            int year = calendar.get(Calendar.YEAR);
            int month = calendar.get(Calendar.MONTH);
            int day = calendar.get(Calendar.DAY_OF_MONTH);
        DatePickerDialog datePickerDialog = new DatePickerDialog(
                    this,
                    (view, year1, month1, dayOfMonth) -> {
                        String date = String.format(Locale.ENGLISH,"%02d/%02d/%04d", dayOfMonth, month1 + 1,year1 );
                        Date.setText(date);
                    },
                    year, month, day);

            datePickerDialog.show();
        });



        currentBalance.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                currentBalAmt();
            }
        });

        findViewById(R.id.addCustomer).setOnClickListener(v ->{
            try{
                BranchCodeString =spinner.getSelectedItem().toString();
                customerIDString=customerID.getText().toString();
                customerNameString=customerName.getText().toString();
                customerNumberString = customerNumber.getText().toString();
                doorNumberString =doorNo.getText().toString();
                CustomerAddressString = CustomerAddress.getText().toString();
                cardNoString = cardNo.getText().toString();
                aadharrNoString = aadharrNo.getText().toString();
                stbNoString = stbNo.getText().toString();
                cafNoString = cafNo.getText().toString();
                customerCreatedDateString = customerCreatedDate.getText().toString();

                pkgNameString = pkgName.getSelectedItem().toString();
                pkgCodeString = pkgCode.getText().toString();
                PKGPriceFloat = Float.parseFloat(pkgPrice.getText().toString());
                pkgIDString = pkgID.getText().toString();

                previousBalanceFloat = Float.parseFloat(previousBalance.getText().toString());
                monthlyChargerFloat = Float.parseFloat(monthlyCharger.getText().toString());
                extraPriceFloat = Float.parseFloat(extraPrice.getText().toString());
                PKGPriceFloat = Float.parseFloat(pkgPrice.getText().toString());
                gstFloat = Float.parseFloat(selectGST.getSelectedItem().toString());
                gstAmountFloat = Float.parseFloat(gst.getText().toString());
                paidAmountFloat = Float.parseFloat(paidAmount.getText().toString());
                packageTypeString = packageType.getText().toString();
                currentBalanceFloat = (previousBalanceFloat + monthlyChargerFloat + extraPriceFloat + gstAmountFloat + PKGPriceFloat) - paidAmountFloat;
                currentBalance.setText(""+currentBalanceFloat);

                CustomerAccountDB CustomerAccountDB = new CustomerAccountDB(this);

                if(customerIDString.equals("") || customerNameString.equals("") || customerNumberString.equals("") || doorNumberString.equals("")  || CustomerAddressString.equals("") || customerCreatedDateString.equals("") ){

                     if(customerIDString.equals(""))
                        Toast.makeText(this, "Enter Customer ID", Toast.LENGTH_SHORT).show();
                    else if(customerNameString.equals(""))
                        Toast.makeText(this, "Enter Customer Name", Toast.LENGTH_SHORT).show();
                    else if(customerNumberString.equals(""))
                        Toast.makeText(this, "Enter Phone Number", Toast.LENGTH_SHORT).show();
                     else if(doorNumberString.equals(""))
                         Toast.makeText(this, "Enter Door Number", Toast.LENGTH_SHORT).show();
                     else if(CustomerAddressString.equals(""))
                         Toast.makeText(this, "Enter Address", Toast.LENGTH_SHORT).show();
                     else if(customerCreatedDateString.equals(""))
                         Toast.makeText(this, "Enter Created Date", Toast.LENGTH_SHORT).show();
                }else {
                    if(CustomerAccountDB.customerIDCheck(customerIDString)){
                        Calendar calendar = Calendar.getInstance();
                        SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
                        try {
                            calendar.setTime(dateFormat.parse(customerCreatedDateString));
                        } catch (ParseException e) {
                            throw new RuntimeException(e);
                        }
                        String nextRenewalDate ;
                        if(!packageType.getText().toString().equals("MONTHLY")){
                            int daysForNextRenewal=Integer.parseInt(packageType.getText().toString());
                            calendar.add(Calendar.DAY_OF_MONTH,daysForNextRenewal);
                            Date date1 = calendar.getTime();
                            nextRenewalDate = dateFormat.format(date1);
                        }
                        else{
                            calendar.add(Calendar.MONTH,1);
                            Date date1 = calendar.getTime();
                            nextRenewalDate = dateFormat.format(date1);
                        }
                        if(CustomerAccountDB.insertDetails(
                                BranchCodeString,customerIDString,customerNameString,customerNumberString,doorNumberString,
                                cardNoString,CustomerAddressString,aadharrNoString,stbNoString,cafNoString,customerCreatedDateString
                                , pkgNameString,pkgCodeString ,pkgIDString,PKGPriceFloat ,previousBalanceFloat ,monthlyChargerFloat ,
                                extraPriceFloat, gstFloat,gstAmountFloat,paidAmountFloat,currentBalanceFloat,packageTypeString,nextRenewalDate
                        )){
                            Toast.makeText(this, "customer account Successful", Toast.LENGTH_SHORT).show();
                            finish();
                        }
                        else
                            Toast.makeText(this, "customer account Failed", Toast.LENGTH_SHORT).show();
                    }
                    else
                        Toast.makeText(this, " CustomerID existed Please Enter another number  ", Toast.LENGTH_SHORT).show();
                }
            }
            catch (Exception ex ){
                Log.d("vineel",ex.getMessage());
                Toast.makeText(this, ""+ex.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }
    private void currentBalAmt(){
        try{
            previousBalanceFloat = Float.parseFloat(previousBalance.getText().toString());
            monthlyChargerFloat = Float.parseFloat(monthlyCharger.getText().toString());
            extraPriceFloat = Float.parseFloat(extraPrice.getText().toString());

            PKGPriceFloat = Float.parseFloat(pkgPrice.getText().toString());
            gstAmountFloat = Float.parseFloat(gst.getText().toString());
            paidAmountFloat = Float.parseFloat(paidAmount.getText().toString());
            currentBalanceFloat = (previousBalanceFloat + monthlyChargerFloat + extraPriceFloat + gstAmountFloat + PKGPriceFloat) - paidAmountFloat;
            currentBalance.setText(""+currentBalanceFloat);
        }
        catch(Exception ex){
        }
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        if(item.getItemId() == android.R.id.home)
            onBackPressed();
        return super.onOptionsItemSelected(item);
    }
}