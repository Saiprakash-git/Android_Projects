package com.cit.cablebilling.database;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.icu.text.SimpleDateFormat;
import android.icu.util.Calendar;
import android.net.ParseException;
import android.util.Log;
import android.widget.Toast;

import androidx.annotation.Nullable;

import java.util.ArrayList;
import java.util.Date;
import java.util.Locale;

public class CustomerAccountDB extends SQLiteOpenHelper {
    private static String TABLE_NAME = "customerAccount";
    public CustomerAccountDB(@Nullable Context context) {
        super(context, "customerAccountDB" , null, 1);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
                                                //0                                       1             2                   3               4               5           6            7            8             9         10          11          12          13           14          15           16                 17                    18             19            20              21            22                   23                     24              25                26                  27
        db.execSQL("create table "+TABLE_NAME+"(id integer primary key autoincrement ,branchCode text,custID text unique,custName text,phoneNumber text,doorNo text, cardNo text ,address text, aadharrNo text,sbtNo text,cafNo text,date text,pkgName text,pkgCode text,pkgID text,PkgPrice real,previousBalance real,monthlyCharge real,extraPrice real,selectGst real ,gst real,paidAmount real , currentBalance real , packageType text , nextRenewalDate text,lastBillDate text)");                          //                                                              //
//        Cursor cursor=db.rawQuery("select custID,paidAmount, nextRenewalDate ,previousBalance from customerAccount where nextRenewalDate <=?",new String[]{dateString});

    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS "+TABLE_NAME);
        onCreate(db);
    }
    public boolean insertDetails(String branchCode,String custID,String custName,String phoneNumber,String doorNo,String cardNo, String address,String aadharrNo,String stbNo , String cafNo , String date ,String pkgName ,String pkgCode , String pkgID , float pkgPrice , float previousBalance , float monthlyCharge ,float extraPrice , float selectGst , float gst ,float paidAmount , float currentBalance , String packageType ,String nextRenewalDate){
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put("branchCode",branchCode);
        cv.put("custID",custID);
        cv.put("custName",custName);
        cv.put("phoneNumber",phoneNumber);
        cv.put("doorNo",doorNo);
        cv.put("cardNo",cardNo);
        cv.put("address",address);
        cv.put("aadharrNo",aadharrNo);
        cv.put("sbtNo",stbNo);
        cv.put("cafNo",cafNo);
        cv.put("date",date);
        cv.put("pkgName",pkgName);
        cv.put("pkgCode",pkgCode);
        cv.put("pkgID",pkgID);
        cv.put("PkgPrice",pkgPrice);
        cv.put("previousBalance",previousBalance);
        cv.put("monthlyCharge",monthlyCharge);
        cv.put("extraPrice",extraPrice);
        cv.put("selectGst",selectGst);
        cv.put("gst",gst);
        cv.put("paidAmount",paidAmount);
        cv.put("currentBalance",currentBalance);
        cv.put("packageType",packageType);
        cv.put("nextRenewalDate", nextRenewalDate);
        cv.put("lastBillDate",date);
        long flag = db.insert(TABLE_NAME,null,cv);
        if(flag==-1)
            return false;
        else
            return true;
    }
    public void updateBalance(Context context )
    {
        CustomerAccountDB sdb=new CustomerAccountDB(context);
        SQLiteDatabase db=sdb.getReadableDatabase();

        try {

            Calendar calendar1 = Calendar.getInstance();
            Date currentDate1 = calendar1.getTime();
            SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy", Locale.getDefault());
            String dateString = dateFormat.format(currentDate1);
            Cursor cursor=db.rawQuery("select custID,currentBalance, nextRenewalDate ,previousBalance from customerAccount where nextRenewalDate <=?",new String[]{dateString});
            Toast.makeText(context, ""+cursor.getCount(), Toast.LENGTH_SHORT).show();
            if(cursor.getCount()>0 && cursor.moveToFirst()) {

                do {
                    SimpleDateFormat format = new SimpleDateFormat("dd/MM/yyyy", Locale.getDefault());
                    Date parsedDate;
                    parsedDate = format.parse(dateString);
                    Calendar calendar = Calendar.getInstance();
                    Date currentDate = calendar.getTime();
                    if (parsedDate != null && (parsedDate.compareTo(currentDate) <=0)) {
                        if (cursor.getFloat(cursor.getColumnIndexOrThrow("currentBalance")) > 0.0) {
                            Float b = (Float) cursor.getFloat(cursor.getColumnIndexOrThrow("previousBalance"));
                            ContentValues cv = new ContentValues();
                            cv.put("previousBalance", b + cursor.getFloat(cursor.getColumnIndexOrThrow("currentBalance")));
                            cv.put("currentBalance", 0.0);
                            int k=db.update("customerAccount", cv, "custID=?", new String[]{cursor.getString(cursor.getColumnIndexOrThrow("custID"))});
                            Toast.makeText(context, ""+k, Toast.LENGTH_SHORT).show();
                        }

                    }

                } while (cursor.moveToNext());
                Toast.makeText(context, "DataBase is Updated", Toast.LENGTH_SHORT).show();
            }


            cursor.close();

        } catch (ParseException e) {
            e.printStackTrace();
        } catch (java.text.ParseException e) {
            throw new RuntimeException(e);
        }
    }

    public String[] getCustDetails(Context context,String cusId)
    {

        CustomerAccountDB sdb=new CustomerAccountDB(context);
        SQLiteDatabase db=sdb.getReadableDatabase();
        Cursor cursor=db.rawQuery("select custID,custName,address,phoneNumber ,currentBalance from "+TABLE_NAME+" where custID= ? ",new String[]{cusId});
        String[] cusdetails = new String[cursor.getColumnCount()]; // Initialize the array with the number of columns

        if (cursor.moveToFirst()) {
            for (int i = 0; i < cursor.getColumnCount(); i++) {
                cusdetails[i] = cursor.getString(i);
            }
        }

        return cusdetails;

    }
    public  ArrayList<String> getAllCusId(Context context,String branchCode)
    {
        CustomerAccountDB cdb=new CustomerAccountDB(context);
        SQLiteDatabase db=cdb.getReadableDatabase();
        Cursor cursor=db.rawQuery("Select custID from "+TABLE_NAME+" where branchCode=? ",new String[]{branchCode});
        ArrayList<String> cusID= new ArrayList<String>();
        while(cursor.moveToNext())
        {
            cusID.add(cursor.getString(0));
        }

        return cusID;
    }

    public boolean customerIDCheck(String customerID){
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor =  db.rawQuery("select custID from "+TABLE_NAME+" where custID = ?",new String[] {customerID});
        if(cursor.getCount()==0)
            return true;
        else
            return false;
    }
    public ArrayList<String> getCustomerCheck(){
        ArrayList<String> data = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor =  db.rawQuery("select custID from "+TABLE_NAME,null);
        if(cursor.moveToFirst()){
            data.add(cursor.getString(0));
        }
        return data;
    }
    public Cursor getCustomerDetails(String CustID){
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("select * from "+TABLE_NAME+" where custID=? ",new String[]{CustID});
        cursor.moveToFirst();
        return cursor;
    }
    public boolean updateDetails(String branchCode,String custID,String custName,String phoneNumber,String doorNo,String cardNo, String address,String aadharrNo,String stbNo , String cafNo,String pkgName ,String pkgCode , String pkgID , float pkgPrice , float previousBalance , float monthlyCharge ,float extraPrice , float selectGst , float gst ,float paidAmount , float currentBalance ,String PackageType,String nextRenewalDate){
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put("branchCode",branchCode);
        cv.put("custName",custName);
        cv.put("phoneNumber",phoneNumber);
        cv.put("doorNo",doorNo);
        cv.put("cardNo",cardNo);
        cv.put("address",address);
        cv.put("aadharrNo",aadharrNo);
        cv.put("sbtNo",stbNo);
        cv.put("cafNo",cafNo);
        cv.put("pkgName",pkgName);
        cv.put("pkgCode",pkgCode);
        cv.put("pkgID",pkgID);
        cv.put("PkgPrice",pkgPrice);
        cv.put("previousBalance",previousBalance);
        cv.put("monthlyCharge",monthlyCharge);
        cv.put("extraPrice",extraPrice);
        cv.put("selectGst",selectGst);
        cv.put("gst",gst);
        cv.put("paidAmount",paidAmount);
        cv.put("currentBalance",currentBalance);
        cv.put("packageType",PackageType);
        cv.put("nextRenewalDate",nextRenewalDate);

        //long flag = db.insert(TABLE_NAME,null,cv);
        long flag = db.update(TABLE_NAME,cv,"custID=?",new String[]{custID});
        if(flag==-1)
            return false;
        else
            return true;
    }
    public  boolean DeleteCustomer(String CustID){
        SQLiteDatabase db = this.getWritableDatabase();
        int flag =  db.delete(TABLE_NAME," custID = ?",new String[] {CustID});
        if(flag==1)
            return true;
        else
            return false;
    }
    public  boolean UpdateCurrentBalance(String CustID, Float currentBalace, String nextRenewalDate,String pkgName,String pkgCode,String pkgID,Float pkgPrice,String PackageType,Float paidAmount,String lastBillDate){
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put("currentBalance",currentBalace);
        cv.put("nextRenewalDate", nextRenewalDate);
        cv.put("pkgName",pkgName);
        cv.put("pkgCode",pkgCode);
        cv.put("pkgID",pkgID);
        cv.put("PkgPrice",pkgPrice);
        cv.put("packageType",PackageType);
        cv.put("paidAmount",paidAmount);
        cv.put("lastBillDate",lastBillDate);
        long flag = db.update(TABLE_NAME,cv,"custID=?",new String[]{CustID});
        if(flag==-1)
            return false;
        else
            return true;
    }
}