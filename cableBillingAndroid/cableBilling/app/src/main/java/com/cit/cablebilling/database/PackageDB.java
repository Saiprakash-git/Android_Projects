package com.cit.cablebilling.database;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import androidx.annotation.Nullable;

import java.util.ArrayList;

public class PackageDB extends SQLiteOpenHelper {
    public PackageDB(@Nullable Context context) {
        super(context, "PackageDB", null, 1);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("create table package (id text primary key , name text , code text , price text , type text)");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("drop table if exists package");
        onCreate(db);
    }
    public boolean insertPackage(String id,String name, String code , String price , String type){
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put("id",id);
        cv.put("name",name);
        cv.put("code",code);
        cv.put("price",price);
        cv.put("type",type);
        long flag= db.insert("package",null,cv);
        if(flag ==-1)
            return false;
        else
            return true;
        }

        public ArrayList<String> getPackName(){

        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("select name from package",null);
            ArrayList<String> data = new ArrayList<>();
            while (cursor.moveToNext()){
                data.add(cursor.getString(0));
            }

        return data;
        }
    public Cursor  getPkgDetails(String pkgName){
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("select * from package where name = ? ",new String[] { pkgName});
        return cursor;
    }

    public String  getAllPkgDetails(){
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("select * from package", null);
        String packageDetails = "";

        while (cursor.moveToNext()) {
            if(!packageDetails.equals("")) {
                packageDetails += "\n";
            }
            for (int i = 0; i < cursor.getColumnCount(); i++) {
                if(i < (cursor.getColumnCount() - 1))
                    packageDetails += cursor.getString(i) + ",";
                else
                    packageDetails += cursor.getString(i);
            }
        }

        cursor.close();
        return packageDetails;
    }

    public boolean deleteTable() {
        SQLiteDatabase db = this.getWritableDatabase();
        return (db.delete("package", null, null)) != -1;
    }
}
