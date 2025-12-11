package com.cit.cablebilling.admin;

import androidx.appcompat.app.AppCompatActivity;

import android.content.SharedPreferences;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.os.Bundle;
import android.widget.CompoundButton;
import android.widget.Switch;
import android.widget.Toast;

import com.cit.cablebilling.R;

public class selectPrintOption extends AppCompatActivity {
    ColorStateList trackColorStateList = new ColorStateList(
            new int[][] {{android.R.attr.state_checked}, {}},
            new int[] { Color.GREEN, Color.RED});
    Switch cust_ID_switch,address_switch,phone_no,sb_no,c_no,caf_no,last_bill,last_paid, prev_bal,pkg_type,
    pkg_id,pkg_code,pkg_price,tax_other,tot_due,discount,paid_amt,next_renewal_date,balance ;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_select_print_option);
            cust_ID_switch = (Switch) findViewById(R.id.custID);
            address_switch = (Switch) findViewById(R.id.address);
            phone_no = (Switch) findViewById(R.id.phoneNo);
            sb_no= (Switch) findViewById(R.id.sbNO);
            c_no= (Switch) findViewById(R.id.cNo);
            caf_no= (Switch) findViewById(R.id.cafNo);
            last_bill= (Switch) findViewById(R.id.lastBill);
            last_paid= (Switch) findViewById(R.id.lastPaid);
            prev_bal= (Switch) findViewById(R.id.prevBal);
            pkg_type = (Switch) findViewById(R.id.pkgType);
            pkg_id= (Switch) findViewById(R.id.pkgID);
            pkg_code= (Switch) findViewById(R.id.pkgCode);
            pkg_price= (Switch) findViewById(R.id.pkgPrice);
            tax_other= (Switch) findViewById(R.id.taxOther);
            tot_due= (Switch) findViewById(R.id.totDue);
            discount= (Switch) findViewById(R.id.discount);
            paid_amt= (Switch) findViewById(R.id.paidAmt);
            next_renewal_date= (Switch) findViewById(R.id.nextRenewalDate);
            balance= (Switch) findViewById(R.id.balance);
            cust_ID_switch.setTrackTintList(trackColorStateList);
            address_switch.setTrackTintList(trackColorStateList);
            phone_no.setTrackTintList(trackColorStateList);
            sb_no.setTrackTintList(trackColorStateList);
            c_no.setTrackTintList(trackColorStateList);
            caf_no.setTrackTintList(trackColorStateList);
            last_bill.setTrackTintList(trackColorStateList);
            last_paid.setTrackTintList(trackColorStateList);
            prev_bal.setTrackTintList(trackColorStateList);
            pkg_type.setTrackTintList(trackColorStateList);
            pkg_id.setTrackTintList(trackColorStateList);
            pkg_code.setTrackTintList(trackColorStateList);
            pkg_price.setTrackTintList(trackColorStateList);
            tax_other.setTrackTintList(trackColorStateList);
            tot_due.setTrackTintList(trackColorStateList);
            discount.setTrackTintList(trackColorStateList);
            paid_amt.setTrackTintList(trackColorStateList);
            next_renewal_date.setTrackTintList(trackColorStateList);
            balance.setTrackTintList(trackColorStateList);
        SharedPreferences printOption = getSharedPreferences("printOption",MODE_PRIVATE);
        if(printOption.getBoolean("CUSTID",true))
            cust_ID_switch.setChecked(true);
        else
            cust_ID_switch.setChecked(false);
        if(printOption.getBoolean("ADDRESS",true))
            address_switch.setChecked(true);
        else
            address_switch.setChecked(false);
        if(printOption.getBoolean("PHONENO",true))
            phone_no.setChecked(true);
        else
            phone_no.setChecked(false);
        if(printOption.getBoolean("SBNO",true))
            sb_no.setChecked(true);
        else
            sb_no.setChecked(false);
        if(printOption.getBoolean("CNO",true))
            c_no.setChecked(true);
        else
            c_no.setChecked(false);
        if(printOption.getBoolean("CAFNO",true))
            caf_no.setChecked(true);
        else
            caf_no.setChecked(false);
        if(printOption.getBoolean("LASTBILLDATE",true))
            last_bill.setChecked(true);
        else
            last_bill.setChecked(false);
        if(printOption.getBoolean("LASTPAIDAMT",true))
            last_paid.setChecked(true);
        else
            last_paid.setChecked(false);
        if(printOption.getBoolean("PREAMT",true))
            prev_bal.setChecked(true);
        else
            prev_bal.setChecked(false);
        if(printOption.getBoolean("BASICPKG",true))
            pkg_type.setChecked(true);
        else
            pkg_type.setChecked(false);
        if(printOption.getBoolean("PKGID",true))
            pkg_id.setChecked(true);
        else
            pkg_id.setChecked(false);
        if(printOption.getBoolean("PKGCODE",true))
            pkg_code.setChecked(true);
        else
            pkg_code.setChecked(false);
        if(printOption.getBoolean("PKGPRICE",true))
            pkg_price.setChecked(true);
        else
            pkg_price.setChecked(false);
        if(printOption.getBoolean("TAXOTHER",true))
            tax_other.setChecked(true);
        else
            tax_other.setChecked(false);
        if(printOption.getBoolean("TOTDUE",true))
            tot_due.setChecked(true);
        else
            tot_due.setChecked(false);
        if(printOption.getBoolean("DISCOUNT",true))
            discount.setChecked(true);
        else
            discount.setChecked(false);
        if(printOption.getBoolean("PAIDAMT",true))
            paid_amt.setChecked(true);
        else
            paid_amt.setChecked(false);
        if(printOption.getBoolean("NXTREDT",true))
            next_renewal_date.setChecked(true);
        else
            next_renewal_date.setChecked(false);
        if(printOption.getBoolean("BALANCE",true))
            balance.setChecked(true);
        else
            balance.setChecked(false);

        cust_ID_switch.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton compoundButton, boolean isChecked) {
                SharedPreferences.Editor editor = printOption.edit();
                if (isChecked) {
                    // The switch is checked
                    editor.putBoolean("CUSTID",true);
                    Toast.makeText(selectPrintOption.this, "CUSTID ENABLE", Toast.LENGTH_SHORT).show();
                    cust_ID_switch.setChecked(true);
                } else {
                    // The switch is unchecked
                    editor.putBoolean("CUSTID",false);
                    Toast.makeText(selectPrintOption.this, "CUSTID DISABLE", Toast.LENGTH_SHORT).show();
                    cust_ID_switch.setChecked(false);
                }
                editor.apply();
            }
        });
        address_switch.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton compoundButton, boolean isChecked) {
                SharedPreferences.Editor editor = printOption.edit();
                if (isChecked) {
                    // The switch is checked
                    editor.putBoolean("ADDRESS",true);
                    Toast.makeText(selectPrintOption.this, "ADDRESS ENABLE", Toast.LENGTH_SHORT).show();
                    address_switch.setChecked(true);
                } else {
                    // The switch is unchecked
                    editor.putBoolean("ADDRESS",false);
                    Toast.makeText(selectPrintOption.this, "ADDRESS DISABLE", Toast.LENGTH_SHORT).show();
                    address_switch.setChecked(false);
                }
                editor.apply();
            }
        });
        phone_no.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton compoundButton, boolean isChecked) {
                SharedPreferences.Editor editor = printOption.edit();
                if (isChecked) {
                    // The switch is checked
                    editor.putBoolean("PHONENO",true);
                    Toast.makeText(selectPrintOption.this, "PHONENO ENABLE", Toast.LENGTH_SHORT).show();
                    phone_no.setChecked(true);
                } else {
                    // The switch is unchecked
                    editor.putBoolean("PHONENO",false);
                    Toast.makeText(selectPrintOption.this, "PHONENO DISABLE", Toast.LENGTH_SHORT).show();
                    phone_no.setChecked(false);
                }
                editor.apply();
            }
        });
        sb_no.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton compoundButton, boolean isChecked) {
                SharedPreferences.Editor editor = printOption.edit();
                if (isChecked) {
                    // The switch is checked
                    editor.putBoolean("SBNO",true);
                    Toast.makeText(selectPrintOption.this, "SBNO ENABLE", Toast.LENGTH_SHORT).show();
                    sb_no.setChecked(true);
                } else {
                    // The switch is unchecked
                    editor.putBoolean("SBNO",false);
                    Toast.makeText(selectPrintOption.this, "SBNO DISABLE", Toast.LENGTH_SHORT).show();
                    sb_no.setChecked(false);
                }
                editor.apply();
            }
        });
        c_no.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton compoundButton, boolean isChecked) {
                SharedPreferences.Editor editor = printOption.edit();
                if (isChecked) {
                    // The switch is checked
                    editor.putBoolean("CNO",true);
                    Toast.makeText(selectPrintOption.this, "C NO ENABLE", Toast.LENGTH_SHORT).show();
                    c_no.setChecked(true);
                } else {
                    // The switch is unchecked
                    editor.putBoolean("CNO",false);
                    Toast.makeText(selectPrintOption.this, "C NO DISABLE", Toast.LENGTH_SHORT).show();
                    c_no.setChecked(false);
                }
                editor.apply();
            }
        });
        caf_no.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton compoundButton, boolean isChecked) {
                SharedPreferences.Editor editor = printOption.edit();
                if (isChecked) {
                    // The switch is checked
                    editor.putBoolean("CAFNO",true);
                    Toast.makeText(selectPrintOption.this, "CAF NO ENABLE", Toast.LENGTH_SHORT).show();
                    caf_no.setChecked(true);
                } else {
                    // The switch is unchecked
                    editor.putBoolean("CAFNO",false);
                    Toast.makeText(selectPrintOption.this, "CAF NO DISABLE", Toast.LENGTH_SHORT).show();
                    caf_no.setChecked(false);
                }
                editor.apply();
            }
        });
        last_bill.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton compoundButton, boolean isChecked) {
                SharedPreferences.Editor editor = printOption.edit();
                if (isChecked) {
                    // The switch is checked
                    editor.putBoolean("LASTBILLDATE",true);
                    Toast.makeText(selectPrintOption.this, "LAST BILL DATE ENABLE", Toast.LENGTH_SHORT).show();
                    last_bill.setChecked(true);
                } else {
                    // The switch is unchecked
                    editor.putBoolean("LASTBILLDATE",false);
                    Toast.makeText(selectPrintOption.this, "LAST BILL DATE DISABLE", Toast.LENGTH_SHORT).show();
                    last_bill.setChecked(false);
                }
                editor.apply();
            }
        });
        last_paid.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton compoundButton, boolean isChecked) {
                SharedPreferences.Editor editor = printOption.edit();
                if (isChecked) {
                    // The switch is checked
                    editor.putBoolean("LASTPAIDAMT",true);
                    Toast.makeText(selectPrintOption.this, "LAST PAID AMT ENABLE", Toast.LENGTH_SHORT).show();
                    last_paid.setChecked(true);
                } else {
                    // The switch is unchecked
                    editor.putBoolean("LASTPAIDAMT",false);
                    Toast.makeText(selectPrintOption.this, "LAST PAID AMT DISABLE", Toast.LENGTH_SHORT).show();
                    last_paid.setChecked(false);
                }
                editor.apply();
            }
        });
        prev_bal.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton compoundButton, boolean isChecked) {
                SharedPreferences.Editor editor = printOption.edit();
                if (isChecked) {
                    // The switch is checked
                    editor.putBoolean("PREAMT",true);
                    Toast.makeText(selectPrintOption.this, "PRE AMT ENABLE", Toast.LENGTH_SHORT).show();
                    prev_bal.setChecked(true);
                } else {
                    // The switch is unchecked
                    editor.putBoolean("PREAMT",false);
                    Toast.makeText(selectPrintOption.this, "PRE AMT DISABLE", Toast.LENGTH_SHORT).show();
                    prev_bal.setChecked(false);
                }
                editor.apply();
            }
        });
        pkg_type.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton compoundButton, boolean isChecked) {
                SharedPreferences.Editor editor = printOption.edit();
                if (isChecked) {
                    // The switch is checked
                    editor.putBoolean("BASICPKG",true);
                    Toast.makeText(selectPrintOption.this, "BASIC PKG ENABLE", Toast.LENGTH_SHORT).show();
                    pkg_type.setChecked(true);
                } else {
                    // The switch is unchecked
                    editor.putBoolean("BASICPKG",false);
                    Toast.makeText(selectPrintOption.this, "BASIC PKG DISABLE", Toast.LENGTH_SHORT).show();
                    pkg_type.setChecked(false);
                }
                editor.apply();
            }
        });
        pkg_id.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton compoundButton, boolean isChecked) {
                SharedPreferences.Editor editor = printOption.edit();
                if (isChecked) {
                    // The switch is checked
                    editor.putBoolean("PKGID",true);
                    Toast.makeText(selectPrintOption.this, "PKG ID ENABLE", Toast.LENGTH_SHORT).show();
                    pkg_id.setChecked(true);
                } else {
                    // The switch is unchecked
                    editor.putBoolean("PKGID",false);
                    Toast.makeText(selectPrintOption.this, "PKG ID DISABLE", Toast.LENGTH_SHORT).show();
                    pkg_id.setChecked(false);
                }
                editor.apply();
            }
        });
        pkg_code.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton compoundButton, boolean isChecked) {
                SharedPreferences.Editor editor = printOption.edit();
                if (isChecked) {
                    // The switch is checked
                    editor.putBoolean("PKGCODE",true);
                    Toast.makeText(selectPrintOption.this, "PKG CODE ENABLE", Toast.LENGTH_SHORT).show();
                    pkg_code.setChecked(true);
                } else {
                    // The switch is unchecked
                    editor.putBoolean("PKGCODE",false);
                    Toast.makeText(selectPrintOption.this, "PKG CODE DISABLE", Toast.LENGTH_SHORT).show();
                    pkg_code.setChecked(false);
                }
                editor.apply();
            }
        });
        pkg_price.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton compoundButton, boolean isChecked) {
                SharedPreferences.Editor editor = printOption.edit();
                if (isChecked) {
                    // The switch is checked
                    editor.putBoolean("PKGPRICE",true);
                    Toast.makeText(selectPrintOption.this, "PKG PRICE ENABLE", Toast.LENGTH_SHORT).show();
                    pkg_price.setChecked(true);
                } else {
                    // The switch is unchecked
                    editor.putBoolean("PKGPRICE",false);
                    Toast.makeText(selectPrintOption.this, "PKG PRICE DISABLE", Toast.LENGTH_SHORT).show();
                    pkg_price.setChecked(false);
                }
                editor.apply();
            }
        });
        tax_other.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton compoundButton, boolean isChecked) {
                SharedPreferences.Editor editor = printOption.edit();
                if (isChecked) {
                    // The switch is checked
                    editor.putBoolean("TAXOTHER",true);
                    Toast.makeText(selectPrintOption.this, "TAX / OTHER ENABLE", Toast.LENGTH_SHORT).show();
                    tax_other.setChecked(true);
                } else {
                    // The switch is unchecked
                    editor.putBoolean("TAXOTHER",false);
                    Toast.makeText(selectPrintOption.this, "TAX / OTHER DISABLE", Toast.LENGTH_SHORT).show();
                    tax_other.setChecked(false);
                }
                editor.apply();
            }
        });
        tot_due.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton compoundButton, boolean isChecked) {
                SharedPreferences.Editor editor = printOption.edit();
                if (isChecked) {
                    // The switch is checked
                    editor.putBoolean("TOTDUE",true);
                    Toast.makeText(selectPrintOption.this, "TOT DUE ENABLE", Toast.LENGTH_SHORT).show();
                    tot_due.setChecked(true);
                } else {
                    // The switch is unchecked
                    editor.putBoolean("TOTDUE",false);
                    Toast.makeText(selectPrintOption.this, "TOT DUE DISABLE", Toast.LENGTH_SHORT).show();
                    tot_due.setChecked(false);
                }
                editor.apply();
            }
        });
        discount.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton compoundButton, boolean isChecked) {
                SharedPreferences.Editor editor = printOption.edit();
                if (isChecked) {
                    // The switch is checked
                    editor.putBoolean("DISCOUNT",true);
                    Toast.makeText(selectPrintOption.this, "DISCOUNT ENABLE", Toast.LENGTH_SHORT).show();
                    discount.setChecked(true);
                } else {
                    // The switch is unchecked
                    editor.putBoolean("DISCOUNT",false);
                    Toast.makeText(selectPrintOption.this, "DISCOUNT DISABLE", Toast.LENGTH_SHORT).show();
                    discount.setChecked(false);
                }
                editor.apply();
            }
        });
        paid_amt.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton compoundButton, boolean isChecked) {
                SharedPreferences.Editor editor = printOption.edit();
                if (isChecked) {
                    // The switch is checked
                    editor.putBoolean("PAIDAMT",true);
                    Toast.makeText(selectPrintOption.this, "PAID AMT ENABLE", Toast.LENGTH_SHORT).show();
                    paid_amt.setChecked(true);
                } else {
                    // The switch is unchecked
                    editor.putBoolean("PAIDAMT",false);
                    Toast.makeText(selectPrintOption.this, "PAID AMT DISABLE", Toast.LENGTH_SHORT).show();
                    paid_amt.setChecked(false);
                }
                editor.apply();
            }
        });
        next_renewal_date.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton compoundButton, boolean isChecked) {
                SharedPreferences.Editor editor = printOption.edit();
                if (isChecked) {
                    // The switch is checked
                    editor.putBoolean("NXTREDT",true);
                    Toast.makeText(selectPrintOption.this, "NEXT RENEWAL DATE ENABLE", Toast.LENGTH_SHORT).show();
                    next_renewal_date.setChecked(true);
                } else {
                    // The switch is unchecked
                    editor.putBoolean("NXTREDT",false);
                    Toast.makeText(selectPrintOption.this, "NEXT RENEWAL DATE DISABLE", Toast.LENGTH_SHORT).show();
                    next_renewal_date.setChecked(false);
                }
                editor.apply();
            }
        });
        balance.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton compoundButton, boolean isChecked) {
                SharedPreferences.Editor editor = printOption.edit();
                if (isChecked) {
                    // The switch is checked
                    editor.putBoolean("BALANCE",true);
                    Toast.makeText(selectPrintOption.this, "BALANCE ENABLE", Toast.LENGTH_SHORT).show();
                    balance.setChecked(true);
                } else {
                    // The switch is unchecked
                    editor.putBoolean("BALANCE",false);
                    Toast.makeText(selectPrintOption.this, "BALANCE DISABLE", Toast.LENGTH_SHORT).show();
                    balance.setChecked(false);
                }
                editor.apply();
            }
        });

    }
}