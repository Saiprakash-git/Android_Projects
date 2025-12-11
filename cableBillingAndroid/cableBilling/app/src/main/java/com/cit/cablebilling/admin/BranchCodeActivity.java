package com.cit.cablebilling.admin;

import androidx.appcompat.app.AppCompatActivity;

import android.annotation.SuppressLint;
import android.app.Dialog;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Toast;

import com.cit.cablebilling.R;
import com.cit.cablebilling.database.BranchCode;
import com.cit.cablebilling.database.PackageDB;
import com.cit.cablebilling.user.CustomCursorAdapter;

public class BranchCodeActivity extends AppCompatActivity {
private EditText branchCodeET,branchDetails;
private ListView listView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_branch_code);
        listView=findViewById(R.id.branchCode_list);
        BranchCodeList();
        findViewById(R.id.addBranchButton).setOnClickListener( v->{
            Dialog dialog = new Dialog(this,R.style.Dialogbox_border);
            dialog.setContentView(R.layout.add_branch_code);
            branchCodeET=dialog.findViewById(R.id.branchCodeET);
            branchDetails=dialog.findViewById(R.id.branchDetails);
            dialog.findViewById(R.id.addBranchCode).setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    String code = branchCodeET.getText().toString();
                    String details=branchDetails.getText().toString();
                    if(code.equals(""))
                        Toast.makeText(BranchCodeActivity.this, "Enter Branch Code ", Toast.LENGTH_SHORT).show();
                    else {
                        BranchCode branchCode = new BranchCode(BranchCodeActivity.this);
                        if(branchCode.checkBranchCode(code)) {
                            if (branchCode.insertbranchCode(code,details)) {
                                Toast.makeText(BranchCodeActivity.this, "Branch Code added ", Toast.LENGTH_SHORT).show();
                                dialog.dismiss();
                            } else
                                Toast.makeText(BranchCodeActivity.this, "Branch Code added Failed", Toast.LENGTH_SHORT).show();
                        }
                        else {
                            Toast.makeText(BranchCodeActivity.this, "Branch Code already exist..", Toast.LENGTH_SHORT).show();
                        }
                    }
                    BranchCodeList();
                }
            });
            dialog.findViewById(R.id.cancelBranch).setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    dialog.dismiss();
                }

            });
            dialog.show();
        });

    }
    private void BranchCodeList() {
        BranchCode sdb = new BranchCode(this);
        SQLiteDatabase db = sdb.getReadableDatabase();
        Cursor cursor = db.rawQuery("Select branchCode,branchdetails, id as _id from BranchCode", null);

        if (cursor != null && cursor.getCount() > 0) {
            CustomCursorAdapter customCursorAdapter = new CustomCursorAdapter(this, cursor, 6);
            listView.setAdapter(customCursorAdapter);
        } else {

        }
    }
}