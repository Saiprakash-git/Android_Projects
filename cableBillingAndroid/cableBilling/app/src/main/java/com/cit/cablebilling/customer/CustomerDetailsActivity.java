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

        import java.util.ArrayList;

public class CustomerDetailsActivity extends AppCompatActivity {

    private EditText customerID,customerName,customerNumber,customerCreatedDate,CustomerAddress,Date,pkgCode,branchCodeSpinner,nextRenewaldateET,
            pkgID,pkgPrice,previousBalanceET,monthlyCharger,extraPrice,paidAmount,gst,doorNo,cardNo,aadharrNo,stbNo,cafNo,PackageType,depositAmountET,discountET
    ,currentBalance,pkgName,selectGST;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_customer_details);
        branchCodeSpinner = findViewById(R.id.spinner);
        customerID = findViewById(R.id.customerID);
        customerName = findViewById(R.id.customerName);
        customerNumber = findViewById(R.id.customerNumber);
        doorNo = findViewById(R.id.doorNo);
        CustomerAddress = findViewById(R.id.customerAddress);
        cardNo = findViewById(R.id.cardNo);
        aadharrNo = findViewById(R.id.aadharrNo);
        stbNo = findViewById(R.id.stb_no);
        cafNo = findViewById(R.id.cafNo);
        previousBalanceET=findViewById(R.id.previousBalance);
        customerCreatedDate = findViewById(R.id.customerCreatedDate);
        pkgCode = findViewById(R.id.pkgCode);
        pkgID = findViewById(R.id.pkgID);
        pkgPrice = findViewById(R.id.pkgPrice);
        pkgName = findViewById(R.id.pkgName);
        Date = findViewById(R.id.customerCreatedDate);
        monthlyCharger = findViewById(R.id.monthlyCharge);
        extraPrice = findViewById(R.id.extraPrice);
        selectGST = findViewById(R.id.selectGST);
        gst = findViewById(R.id.gst);
        paidAmount = findViewById(R.id.paidAmount);
        PackageType = findViewById(R.id.packageType1);
        currentBalance = findViewById(R.id.currentBalance);
        nextRenewaldateET=findViewById(R.id.customerNextRenewalDate);
        CustomerAccountDB CustomerAccountDB = new CustomerAccountDB(this);
        Cursor cursor = CustomerAccountDB.getCustomerDetails(getIntent().getStringExtra("CustID").toString());
        if (cursor.getCount() > 0) {
            branchCodeSpinner.setText(cursor.getString(1));
            customerID.setText(cursor.getString(2));
            customerName.setText(cursor.getString(3));
            customerNumber.setText(cursor.getString(4));
            doorNo.setText(cursor.getString(5));
            cardNo.setText(cursor.getString(6));
            CustomerAddress.setText(cursor.getString(7));
            aadharrNo.setText(cursor.getString(8));
            stbNo.setText(cursor.getString(9));
            cafNo.setText(cursor.getString(10));
            customerCreatedDate.setText(cursor.getString(11));
            pkgName.setText(cursor.getString(12));
            pkgCode.setText(cursor.getString(13));
            pkgID.setText(cursor.getString(14));
            pkgPrice.setText(cursor.getString(15));
            previousBalanceET.setText(cursor.getString(16));
            monthlyCharger.setText(cursor.getString(17));
            extraPrice.setText(cursor.getString(18));
            selectGST.setText(cursor.getString(21));
            gst.setText(cursor.getString(20));
            paidAmount.setText(cursor.getString(21));
            currentBalance.setText(cursor.getString(22));
            PackageType.setText(cursor.getString(23));
            nextRenewaldateET.setText(cursor.getString(24));
            Toolbar toolbar = (Toolbar) findViewById(R.id.toolBar);
            setSupportActionBar(toolbar);

            if (getSupportActionBar() != null) {
                getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            }

        }
    }
    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        if(item.getItemId() == android.R.id.home)
            onBackPressed();
        return super.onOptionsItemSelected(item);
    }
}
