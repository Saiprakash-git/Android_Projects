package com.cit.cablebilling.database;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.util.Log;
import android.widget.Toast;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.util.Log;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Locale;


public class TransactionDB extends SQLiteOpenHelper {

    private final static String DATABASE_NAME="Transaction.db";
    private final static String TABLE_NAME="TransactionDetails";
    private final static String CUST_NAME = "CUST_NAME";
    private final static String CUST_ID = "CUST_ID";
    private final static String RECEIPT_NO = "RECEIPT_NO";
    private final static String RECEIPT_DATE = "RECEIPT_DATE";
    private final static String RECEIPT_TIME= "RECEIPT_TIME";
    private final static String PAID_AMOUNT = "PAID_AMOUNT";
    private final static String  CURRENT_AMOUNT= "CURRENT_AMOUNT";
    Context context;
    public TransactionDB(Context context)
    {
        super(context,DATABASE_NAME,null,1);
        this.context=context;
    }
    @Override
    public void onCreate(SQLiteDatabase sqLiteDatabase) {
        sqLiteDatabase.execSQL("Create table "+TABLE_NAME+" ( "+ CUST_ID+" text," +
                RECEIPT_NO+" integer primary key , "+
                RECEIPT_DATE+" DATE DEFAULT (DATE('NOW')) ," +
                RECEIPT_TIME+" text , " +
                PAID_AMOUNT+"  real , " +
                "discount"+"  text , " +
                CURRENT_AMOUNT+"  real , " +
                " FOREIGN KEY (CUST_ID) REFERENCES customerAccount(custID))");
    }

    @Override
    public void onUpgrade(SQLiteDatabase sqLiteDatabase, int i, int i1) {
        sqLiteDatabase.execSQL("DROP TABLE IF EXISTS "+TABLE_NAME);
        onCreate(sqLiteDatabase);

    }
    public Boolean insertReceiptRecord(String custId, long receiptNo, String time, float paidAmount, float currentBalance,String discount) {
        SQLiteDatabase db = this.getWritableDatabase();

        ContentValues contentValues = new ContentValues();
        contentValues.put(CUST_ID, custId);
        contentValues.put(RECEIPT_NO, receiptNo);
        contentValues.put(RECEIPT_TIME, time);
        contentValues.put(PAID_AMOUNT, paidAmount);
        contentValues.put(CURRENT_AMOUNT, currentBalance);
        contentValues.put("discount", discount);
        long flag = db.insert(TABLE_NAME, null, contentValues);
        return flag != -1;
    }

   /* public int getLastReceiptNumber(){
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor= db.rawQuery("select RECEIPT_NO from TransactionDetails order by " +RECEIPT_NO ,null);

        int lastReciptNumber = 0;
        if(cursor.getCount()>0)
        {
            if(cursor.moveToLast()){
                String receiptNumStr = cursor.getString(0);
                int num = Integer.parseInt(receiptNumStr.substring(receiptNumStr.length() - 4));
                Log.d("Receipt Number", num + "");

                if (num > lastReciptNumber) {
                    lastReciptNumber = num;
                }
            }
        }
        return lastReciptNumber;
    }*/
   public int getLastReceiptNumber(){
       SQLiteDatabase db = this.getReadableDatabase();

       // Format the current date in the 'yyyy-MM-dd' format
       String currentDate = new SimpleDateFormat("dd/MM/yyyy", Locale.getDefault()).format(new Date());

       // Extract the month and year from the formatted date
       String[] parts = currentDate.split("/");
       String monthYear = parts[1] + "/" + parts[2];  // Assuming 'dd/MM/yyyy' format

       Cursor cursor= db.rawQuery("select "+ RECEIPT_NO +" from "+ TABLE_NAME +" Where strftime('%m/%Y', " + RECEIPT_DATE + ") = ?", new String[]{monthYear});

       int lastReciptNumber = 0;
       if(cursor.getCount()>0)
       {
           if(cursor.moveToLast()){
               String receiptNumStr = cursor.getString(0);
               int num = Integer.parseInt(receiptNumStr.substring(receiptNumStr.length() - 4));
               Log.d("Receipt Number", num + "");

               if (num > lastReciptNumber) {
                   lastReciptNumber = num;
               }
           }
       }
       cursor.close();
       return lastReciptNumber;
   }
    public boolean deleteTable(){
        SQLiteDatabase db = this.getWritableDatabase();
        int noOf = db.delete("TransactionDetails",null,null);
        if(noOf >= 0){
            return true;
        }
        else
            return false;
    }
}
