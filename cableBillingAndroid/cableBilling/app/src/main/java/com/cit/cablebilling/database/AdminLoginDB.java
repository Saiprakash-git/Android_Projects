package com.cit.cablebilling.database;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import androidx.annotation.Nullable;

public class AdminLoginDB extends SQLiteOpenHelper {

    public AdminLoginDB(@Nullable Context context) {
        super(context, "AdminLoginDB", null, 1);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL(" create table adminLogin (id integer primary key autoincrement , adminUsername text , adminPassword text ) ");

    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int i, int i1) {
        db.execSQL("drop table if exists adminLogin");
        onCreate(db);
    }
    public Boolean adminInsert(String adminName,String adminPassword){
        SQLiteDatabase db= this.getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put("adminUsername", adminName);
        cv.put("adminPassword", adminPassword);
        long flag=db.insert("adminLogin",null, cv);
        if(flag==-1)
            return false;
        else
            return true;
    }
    public Boolean UsernameChecked(String name){
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery(" select adminUsername from adminLogin where adminUsername =? ", new String[] {name});
        if(cursor.getCount()==1)
            return true;
        else
            return false;
    }
    public boolean loginCheck(String name , String password){
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor =  db.rawQuery("select * from adminLogin where adminUsername =? and  adminPassword =?", new String[] {name,password});
        if(cursor.getCount()==1)
            return true;
        else
            return false;
    }
    public boolean changePassword(String username,String password){
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put("adminPassword",password);
        int updateRow = db.update("adminLogin",cv, "adminUsername = ?",new String[] {username});
        if(updateRow==1)
            return true;
        else
            return false;
    }
    public boolean deleteAdmin(String username){
        SQLiteDatabase db = this.getWritableDatabase();
        int deleteRow=db.delete("adminLogin","adminUsername=?",new String[] {username});
        if(deleteRow==1)
            return true;
        else
            return false;
    }


}


