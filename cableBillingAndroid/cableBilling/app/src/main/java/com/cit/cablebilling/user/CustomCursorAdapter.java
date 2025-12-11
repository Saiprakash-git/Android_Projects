package com.cit.cablebilling.user;


import android.app.Activity;
import android.app.AlertDialog;
import android.app.Dialog;
import android.content.ContentValues;
import android.content.Context;
import android.content.DialogInterface;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.CursorAdapter;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.ListView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.cit.cablebilling.R;
import com.cit.cablebilling.admin.PackageListAcitivity;
import com.cit.cablebilling.database.BranchCode;
import com.cit.cablebilling.database.PackageDB;

public class CustomCursorAdapter extends CursorAdapter {
    private int j;


    public CustomCursorAdapter(Context context, Cursor cursor, int i)
    {
        super(context,cursor,0);
        j=i;

    }
    @Override
    public View newView(Context context, Cursor cursor, ViewGroup viewGroup) {
        View view=null;

        if(j==1) {
            view = LayoutInflater.from(context).inflate(R.layout.branch_code_list,viewGroup,false);
        } else if (j==2) {
            view = LayoutInflater.from(context).inflate(R.layout.user_list,viewGroup,false);
        }
        else if (j==3) {
            view = LayoutInflater.from(context).inflate(R.layout.admin_list,viewGroup,false);
        }
        else if (j==4||j==7) {
            view = LayoutInflater.from(context).inflate(R.layout.customer_list,viewGroup,false);
        }
        else if(j==5)
        {
            view = LayoutInflater.from(context).inflate(R.layout.package_list,viewGroup,false);
        }
        else if(j==6)
        {
            view = LayoutInflater.from(context).inflate(R.layout.branch_list_admin,viewGroup,false);
        }
        return view;
    }

    @Override
    public void bindView(View view, Context context, Cursor cursor) {

        if (j == 1) {
            TextView textView = view.findViewById(R.id.BranchNameDis);
            textView.setText(cursor.getString(cursor.getColumnIndexOrThrow("branchCode")));
        } else if (j == 2) {
            TextView textView = view.findViewById(R.id.UserNameDis);
            textView.setText(cursor.getString(cursor.getColumnIndexOrThrow("userUsername")));
        } else if (j == 3) {
            TextView textView = view.findViewById(R.id.AdminNameDis);
            textView.setText(cursor.getString(cursor.getColumnIndexOrThrow("adminUsername")));
        } else if (j == 4) {
            TextView textView = view.findViewById(R.id.CustNameDis);
            TextView textView2 = view.findViewById(R.id.CustIdDis);
            textView.setText("NAME : " + cursor.getString(cursor.getColumnIndexOrThrow("custName")));
            textView2.setText("ID        : " + cursor.getString(cursor.getColumnIndexOrThrow("custID")));
        } else if (j == 5) {
            TextView textView = view.findViewById(R.id.PackageNameDis);
            textView.setText(cursor.getString(cursor.getColumnIndexOrThrow("name")));
            view.findViewById(R.id.deletePack).setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {

                    PackageDB db = new PackageDB(context);
                    SQLiteDatabase database = db.getWritableDatabase();
                    AlertDialog.Builder alertdialogBuilder = new AlertDialog.Builder(context);
                    alertdialogBuilder.setMessage("Do you want to delete the package ?");
                    alertdialogBuilder.setTitle("Alert!");
                    alertdialogBuilder.setIcon(R.drawable.delete_svgrepo_com);
                    alertdialogBuilder.setPositiveButton("OK", new DialogInterface.OnClickListener() {
                        public void onClick(DialogInterface dialog, int which) {
                            database.delete("package", "name=?", new String[]{String.valueOf(textView.getText())});
                            Cursor cursor2 = database.rawQuery("Select name,code,type,price,id as _id from package", null);
                            changeCursor(cursor2);

                        }
                    });


                    alertdialogBuilder.setNegativeButton("Cancel", new DialogInterface.OnClickListener() {
                        public void onClick(DialogInterface dialog, int which) {

                        }
                    });
                    AlertDialog alertDialog = alertdialogBuilder.create();
                    alertDialog.show();

                }
            });
        } else if (j == 6) {
            TextView textView = view.findViewById(R.id.BranchNameDis);
            textView.setText(cursor.getString(cursor.getColumnIndexOrThrow("branchCode")));
            view.findViewById(R.id.deleteBranch).setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {

                    BranchCode db = new BranchCode(context);
                    SQLiteDatabase database = db.getWritableDatabase();
                    AlertDialog.Builder alertdialogBuilder = new AlertDialog.Builder(context);
                    alertdialogBuilder.setMessage("Do you want to delete the package ?");
                    alertdialogBuilder.setTitle("Alert!");
                    alertdialogBuilder.setIcon(R.drawable.delete_svgrepo_com);
                    alertdialogBuilder.setPositiveButton("OK", new DialogInterface.OnClickListener() {
                        public void onClick(DialogInterface dialog, int which) {
                            database.delete("BranchCode", "branchCode=?", new String[]{String.valueOf(textView.getText())});
                            Cursor cursor2 = database.rawQuery("Select branchCode, id as _id from BranchCode", null);
                            changeCursor(cursor2);

                        }
                    });

                    alertdialogBuilder.setNegativeButton("Cancel", new DialogInterface.OnClickListener() {
                        public void onClick(DialogInterface dialog, int which) {

                        }
                    });
                    AlertDialog alertDialog = alertdialogBuilder.create();
                    alertDialog.show();

                }
            });
            view.findViewById(R.id.updateBranch).setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {

                    Dialog dialog = new Dialog(context);
                    dialog.setContentView(R.layout.branch_list_update_dialog);
                    EditText text = dialog.findViewById(R.id.branchCodeET2);
                    EditText text2 = dialog.findViewById(R.id.branchDetails2);
                    BranchCode db = new BranchCode(context);
                    SQLiteDatabase database = db.getWritableDatabase();
                    Cursor cursor1 = database.rawQuery("Select branchCode,branchdetails, id as _id from BranchCode where branchCode=?", new String[]{textView.getText().toString()});
                    cursor1.moveToNext();
                    text.setText(cursor1.getString(cursor1.getColumnIndexOrThrow("branchCode")));
                    text2.setText(cursor1.getString(cursor1.getColumnIndexOrThrow("branchdetails")));
                    dialog.findViewById(R.id.updateBranchCode).setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View view) {
                            AlertDialog.Builder alertdialogBuilder = new AlertDialog.Builder(context);
                            alertdialogBuilder.setMessage("Do you want to update the package ?");
                            alertdialogBuilder.setTitle("Alert!");
                            alertdialogBuilder.setIcon(R.drawable.edit_button_svgrepo_com__1_);
                            alertdialogBuilder.setPositiveButton("OK", new DialogInterface.OnClickListener() {
                                public void onClick(DialogInterface dialog1, int which) {
                                    BranchCode db = new BranchCode(context);
                                    SQLiteDatabase database = db.getWritableDatabase();
                                    ContentValues cv = new ContentValues();
                                    cv.put("branchCode", text.getText().toString());
                                    cv.put("branchdetails", text2.getText().toString());
                                    database.update("BranchCode", cv, "branchCode = ?", new String[]{String.valueOf(textView.getText())});
                                    Cursor cursor2 = database.rawQuery("Select branchCode,branchdetails, id as _id from BranchCode ", null);
                                    changeCursor(cursor2);
                                    dialog.dismiss();

                                }
                            });

                            alertdialogBuilder.setNegativeButton("Cancel", new DialogInterface.OnClickListener() {
                                public void onClick(DialogInterface dialog, int which) {
                                    dialog.dismiss();
                                }
                            });
                            AlertDialog alertDialog = alertdialogBuilder.create();
                            alertDialog.show();

                        }
                    });

                    dialog.findViewById(R.id.cancelBranch2).setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View view) {
                            dialog.dismiss();
                        }
                    });

                    dialog.show();
                }

            });


        }
        else if (j == 7)
        {
            TextView textView = view.findViewById(R.id.CustNameDis);
            TextView textView2 = view.findViewById(R.id.CustIdDis);
            TextView textView3 = view.findViewById(R.id.preBalDis);
            TextView textView4 = view.findViewById(R.id.curBalDis);
            textView.setText("NAME : " + cursor.getString(cursor.getColumnIndexOrThrow("custName")));
            textView2.setText("ID        : " + cursor.getString(cursor.getColumnIndexOrThrow("custID")));
            textView3.setText("PREV-BAL : " + cursor.getString(cursor.getColumnIndexOrThrow("previousBalance")));
            textView4.setText("CURR-BAL   : " + cursor.getString(cursor.getColumnIndexOrThrow("currentBalance")));
        }



    }
}