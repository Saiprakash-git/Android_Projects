package com.cit.cablebilling.user;

import android.content.Intent;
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
import com.cit.cablebilling.database.CustomerAccountDB;
import com.cit.cablebilling.database.UserLoginDB;

public class User_List_Fragment extends Fragment {

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View rootview= inflater.inflate(R.layout.fragment_branch_list, container, false);
        // Inflate the layout for this fragment
        ListView listView=rootview.findViewById(R.id.branch_List);

        if(listView!=null) {
            UserLoginDB sdb = new UserLoginDB(requireContext());
            SQLiteDatabase db = sdb.getReadableDatabase();
            Cursor cursor=db.rawQuery("Select userUsername,id as _id from userLogin",null);
            if (cursor != null) {
                CustomCursorAdapter customCursorAdapter = new CustomCursorAdapter(requireContext(), cursor, 2);
                listView.setAdapter(customCursorAdapter);
            }
        }
        return rootview;
    }
}