package com.cit.cablebilling.admin;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ListView;

import com.cit.cablebilling.R;
import com.cit.cablebilling.database.AdminLoginDB;
import com.cit.cablebilling.user.CustomCursorAdapter;


public class Admin_List_Fragment extends Fragment {

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View rootview= inflater.inflate(R.layout.fragment_admin_list, container, false);
        // Inflate the layout for this fragment
        ListView listView=rootview.findViewById(R.id.admin_List);
        if(listView!=null) {
            AdminLoginDB sdb = new AdminLoginDB(requireContext());
            SQLiteDatabase db = sdb.getReadableDatabase();
            Cursor cursor=db.rawQuery("Select adminUsername,id as _id from adminLogin",null);
            if (cursor != null) {
                CustomCursorAdapter customCursorAdapter = new CustomCursorAdapter(requireContext(), cursor, 3);
                listView.setAdapter(customCursorAdapter);
            }
        }
        return rootview;
    }
}