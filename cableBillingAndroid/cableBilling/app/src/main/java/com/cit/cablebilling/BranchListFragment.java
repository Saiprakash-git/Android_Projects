package com.cit.cablebilling;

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

import com.cit.cablebilling.user.BillingDetailsActivity;
import com.cit.cablebilling.database.BranchCode;
import com.cit.cablebilling.user.BillingActivity;
import com.cit.cablebilling.user.CustomCursorAdapter;

/**
 * A simple {@link Fragment} subclass.
 *
 * create an instance of this fragment.
 */
public class BranchListFragment extends Fragment {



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
            BranchCode sdb = new BranchCode(requireContext());
            SQLiteDatabase db = sdb.getReadableDatabase();
            Cursor cursor = db.rawQuery("Select branchCode,id as _id from BranchCode", null);
            if (cursor != null) {
                CustomCursorAdapter customCursorAdapter = new CustomCursorAdapter(requireContext(), cursor, 1);
                listView.setAdapter(customCursorAdapter);
                listView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
                    @Override
                    public void onItemClick(AdapterView<?> adapterView, View view, int i, long l) {
                        Cursor mcursor = (Cursor) adapterView.getItemAtPosition(i);
                        if (mcursor != null) {
                            String branchCode = mcursor.getString(mcursor.getColumnIndexOrThrow("branchCode"));
                            Intent intent = new Intent(requireContext(), BillingDetailsActivity.class);
                            intent.putExtra("branchCode",branchCode);
                            startActivity(intent);
                        }
                    }
                });
            }
        }
        return rootview;
    }
}