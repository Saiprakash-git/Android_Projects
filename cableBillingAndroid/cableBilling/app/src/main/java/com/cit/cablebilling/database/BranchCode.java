package com.cit.cablebilling.database;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import androidx.annotation.Nullable;

import java.util.ArrayList;

public class BranchCode extends SQLiteOpenHelper {
    public BranchCode(@Nullable Context context) {
        super(context, "BranchCodeDB" , null, 1);
    }
    @Override
    public void onCreate(SQLiteDatabase db) {
     db.execSQL("create table BranchCode ( id  integer  primary key autoincrement , branchCode text , branchdetails text)");
    }
    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("drop table if exists  BranchCode");
        onCreate(db);
    }
    public boolean insertbranchCode(String branchCodeString,String branchCodeDetailsString){
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put("branchCode",branchCodeString);
        cv.put("branchdetails",branchCodeDetailsString);
        long flag =db.insert("BranchCode",null,cv);
        if(flag ==-1)
            return false;
        else
            return true;
    }
    public boolean checkBranchCode(String branchCode){
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("select * from BranchCode where branchCode =?" , new String[] {branchCode});
        if (cursor.getCount() > 0)
            return false;
        else return true;       
    }
    public ArrayList<String> returnBranch(){
        SQLiteDatabase db = this.getReadableDatabase();
        ArrayList<String> data= new ArrayList<>();
        Cursor cursor  = db.rawQuery("select branchCode from BranchCode",null);
        while(cursor.moveToNext()){
            data.add(cursor.getString(0));
        }
        return data;
    }
    public boolean deleteTable() {
        SQLiteDatabase db = this.getWritableDatabase();
        return (db.delete("BranchCode", null, null)) != -1;
    }
}
