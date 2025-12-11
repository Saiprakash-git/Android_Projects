package com.cit.cablebilling.customer;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import android.app.Dialog;
import android.content.DialogInterface;
import android.database.Cursor;
import android.os.Bundle;
import android.util.Log;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.AutoCompleteTextView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ScrollView;
import android.widget.Spinner;
import android.widget.Toast;

import com.cit.cablebilling.R;
import com.cit.cablebilling.database.BranchCode;
import com.cit.cablebilling.database.CustomerAccountDB;
import com.cit.cablebilling.database.PackageDB;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;

public class UpdateCustomer extends AppCompatActivity {
    private AutoCompleteTextView autoCompleteTextView;
    private String custID;

    private EditText customerID,customerName,customerNumber,customerCreatedDate,CustomerAddress,Date,pkgCode,
            pkgID,pkgPrice,previousBalance,monthlyCharger,extraPrice,paidAmount,gst,doorNo,cardNo,aadharrNo,stbNo,cafNo;
    private String customerIDString,customerNameString,customerCreatedDateString,CustomerAddressString,BranchCodeString,
            customerNumberString,doorNumberString,cardNoString,aadharrNoString,stbNoString,cafNoString,pkgNameString,pkgCodeString,pkgIDString;
    private Spinner branchCodeSpinner,pkgName,selectGST;
    private float PKGPriceFloat,gstAmountFloat,previousBalanceFloat,monthlyChargerFloat,extraPriceFloat,paidAmountFloat,currentBalanceFloat,gstFloat;
    private BranchCode BranchCode;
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

    private EditText PackageType;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_update_delete_customer);

        Toolbar toolbar = (Toolbar) findViewById(R.id.toolBar);
        setSupportActionBar(toolbar);

        if(getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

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
        previousBalance = findViewById(R.id.previousBalance);
        monthlyCharger = findViewById(R.id.monthlyCharge);
        extraPrice = findViewById(R.id.extraPrice);
        selectGST = findViewById(R.id.selectGST);
        gst=findViewById(R.id.gst);
        paidAmount = findViewById(R.id.paidAmount);
        PackageType=findViewById(R.id.packageType1);
        currentBalance = findViewById(R.id.currentBalance);
        scrollView = findViewById(R.id.scrollView);
        scrollView.setVisibility(View.INVISIBLE);
        previousBalance.setText(""+0);
        monthlyCharger.setText(""+0);
        extraPrice.setText(""+0);
        paidAmount.setText(""+0);

        try{
            BranchCode = new BranchCode(this);
            branch_code_AL = BranchCode.returnBranch();
            if(branch_code_AL.size()>0) {
                branch_code_adapter = new ArrayAdapter(this, android.R.layout.simple_spinner_item, branch_code_AL);
                branchCodeSpinner.setAdapter(branch_code_adapter);
            }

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
                            currentBalAmt();
                        }
                        catch (Exception exception){
                            Toast.makeText(UpdateCustomer.this, ""+exception, Toast.LENGTH_SHORT).show();
                        }
                    }
                }
                @Override
                public void onNothingSelected(AdapterView<?> parent) {
                }
            });

            autoCompleteTextView.findViewById(R.id.custIDAutoCompleted);
            auto_AL = CustomerAccountDB.getCustomerCheck();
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
                        get_variable = cursor.getString(1);
                        swap_index = branch_code_AL.indexOf(get_variable);
                        if(swap_index !=-1)
                        {
                            swap_variable = branch_code_AL.get(0);
                            branch_code_AL.set(0, get_variable);
                            branch_code_AL.set(swap_index, swap_variable);
                            branch_code_adapter.notifyDataSetChanged();
                            branchCodeSpinner.setAdapter(branch_code_adapter);
                        }
                        else{
                            Toast.makeText(this, "Error Branch Code not there", Toast.LENGTH_SHORT).show();
                        }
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
                        pkgPrice.setText(cursor.getString(5));

                        get_variable = cursor.getString(12);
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

                        previousBalance.setText(cursor.getString(16));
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

                    }
                    else{
                        Toast.makeText(this, "Customer ID not there ", Toast.LENGTH_SHORT).show();
                    }
                }
            });

            findViewById(R.id.UpdateCustomer).setOnClickListener(v->{

                BranchCodeString =branchCodeSpinner.getSelectedItem().toString();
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
                currentBalanceFloat = (previousBalanceFloat + monthlyChargerFloat + extraPriceFloat + gstAmountFloat + PKGPriceFloat) - paidAmountFloat;
                currentBalance.setText(""+currentBalanceFloat);
                packageTypeString=PackageType.getText().toString();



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
                    Calendar calendar = Calendar.getInstance();
                    SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
                    try {
                        calendar.setTime(dateFormat.parse(customerCreatedDateString));
                    } catch (ParseException e) {
                        throw new RuntimeException(e);
                    }
                    String nextRenewalDate ;
                    if(!PackageType.getText().toString().equals("MONTHLY")){
                        int daysForNextRenewal=Integer.parseInt(PackageType.getText().toString());
                        calendar.add(Calendar.DAY_OF_MONTH,daysForNextRenewal);
                        java.util.Date date1 = calendar.getTime();
                        nextRenewalDate = dateFormat.format(date1);
                    }
                    else{
                        calendar.add(Calendar.MONTH,1);
                        Date date1 = calendar.getTime();
                        nextRenewalDate = dateFormat.format(date1);
                    }
                    if(CustomerAccountDB.updateDetails(
                            BranchCodeString,customerIDString,customerNameString,customerNumberString,doorNumberString,
                            cardNoString,CustomerAddressString,aadharrNoString,stbNoString,cafNoString
                            , pkgNameString,pkgCodeString ,pkgIDString,PKGPriceFloat ,previousBalanceFloat ,monthlyChargerFloat ,
                            extraPriceFloat, gstFloat,gstAmountFloat,paidAmountFloat,currentBalanceFloat,packageTypeString,nextRenewalDate
                    )){
                        Toast.makeText(this, "customer updated Successful", Toast.LENGTH_SHORT).show();
                        finish();
                    }
                    else
                        Toast.makeText(this, "customer updated Failed", Toast.LENGTH_SHORT).show();

                }
            });

            findViewById(R.id.DeleteCustomer).setOnClickListener(v ->{
                customerIDString=customerID.getText().toString();
                cursor = CustomerAccountDB.getCustomerDetails(custID);
                if(cursor.getCount()>0) {
                    customerNameString =  cursor.getString(3);
                    AlertDialog.Builder alertDialog = new AlertDialog.Builder(this);
                    alertDialog.setIcon(R.drawable.baseline_delete_24);
                    alertDialog.setTitle("DO YOU WANT  TO DELETE THIS CUSTOMER ?");
                    alertDialog.setMessage("CUSTOMER ID :" + customerIDString+
                            "\nCUSTOMER NAME :"+customerNameString
                    );
                    alertDialog.setPositiveButton("CANCEL", new DialogInterface.OnClickListener() {
                        @Override
                        public void onClick(DialogInterface dialog, int which) {
                            dialog.dismiss();
                        }
                    });
                    alertDialog.setNegativeButton("DELETE", new DialogInterface.OnClickListener() {
                        @Override
                        public void onClick(DialogInterface dialog, int which) {
                            if(CustomerAccountDB.DeleteCustomer(customerIDString)){
                                Toast.makeText(UpdateCustomer.this, "DELETE CUSTOMER SUCCESSFUL", Toast.LENGTH_SHORT).show();
                                finish();
                            }
                            else
                                Toast.makeText(UpdateCustomer.this, "DELETE CUSTOMER FAILED", Toast.LENGTH_SHORT).show();
                            dialog.dismiss();
                        }
                    });
                    alertDialog.show();
                }
                else
                    Toast.makeText(this, "Customer Not existed with this customer ID", Toast.LENGTH_SHORT).show();

            });

        }
        catch (Exception ex){
            Toast.makeText(this, ""+ex, Toast.LENGTH_SHORT).show();
            Log.e("error2",""+ex);
        }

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
