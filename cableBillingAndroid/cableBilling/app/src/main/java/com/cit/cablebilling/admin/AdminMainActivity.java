package com.cit.cablebilling.admin;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;

import com.cit.cablebilling.MainActivity;
import com.cit.cablebilling.R;

public class AdminMainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin_main);
        findViewById(R.id.uploadDownload).setOnClickListener(v -> startActivity(new Intent(this, UploadDownloadActivity.class)));
        findViewById(R.id.deleteFiles).setOnClickListener(v -> startActivity(new Intent(this, DeleteFilesActivity.class)));
        findViewById(R.id.settings).setOnClickListener(v -> startActivity(new Intent(this, SettingsActivity.class)));
        findViewById(R.id.setOperatorPn_No).setOnClickListener(v -> startActivity(new Intent(this, SetPhoneNumberActivity.class)));
        findViewById(R.id.machineInfo).setOnClickListener(v -> startActivity(new Intent(this, MachineInfoActivity.class)));
        findViewById(R.id.logoutAdmin).setOnClickListener(v ->{
            SharedPreferences login = getSharedPreferences("login",MODE_PRIVATE);
            SharedPreferences.Editor edit = login.edit();
            edit.putBoolean("admin",false);
            edit.putBoolean("user",false);
            edit.apply();
            startActivity(new Intent(this, MainActivity.class));
            finish();

        });
    }
}

/*
* <?xml version="1.0" encoding="utf-8"?>
<ScrollView xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    xmlns:tools="http://schemas.android.com/tools"
    android:layout_width="match_parent"
    android:layout_height="wrap_content"
    android:gravity="center"
    android:orientation="vertical"
    tools:context=".admin.AdminMainActivity">
    <androidx.appcompat.widget.LinearLayoutCompat
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:orientation="vertical"
        android:gravity="center"
        >
        <androidx.cardview.widget.CardView
            android:id="@+id/uploadDownload"
            android:layout_width="200dp"
            android:layout_height="200dp"
            app:cardElevation="10dp"
            app:cardUseCompatPadding="true"
            android:clickable="true"
            android:focusable="true"
            android:foreground="?attr/selectableItemBackground"
            app:cardCornerRadius="20dp">
            <LinearLayout
                android:layout_width="match_parent"
                android:layout_height="match_parent"
                android:gravity="center">
                <TextView
                    android:layout_width="wrap_content"
                    android:layout_height="wrap_content"
                    android:text="Upload/Download"
                    android:padding="10dp"
                    android:textAlignment="center"
                    android:textSize="30dp"
                    />
            </LinearLayout>
        </androidx.cardview.widget.CardView>
        <androidx.cardview.widget.CardView
            android:id="@+id/deleteFiles"
            android:layout_width="200dp"
            android:layout_height="200dp"
            app:cardElevation="10dp"
            app:cardUseCompatPadding="true"
            android:clickable="true"
            android:focusable="true"
            android:foreground="?attr/selectableItemBackground"
            app:cardCornerRadius="20dp">
            <LinearLayout
                android:layout_width="match_parent"
                android:layout_height="match_parent"
                android:gravity="center">
                <TextView
                    android:layout_width="wrap_content"
                    android:layout_height="wrap_content"
                    android:padding="10dp"
                    android:textAlignment="center"
                    android:text="Delete Files"
                    android:textSize="30dp"
                    />
            </LinearLayout>
        </androidx.cardview.widget.CardView>
        <androidx.cardview.widget.CardView
            android:id="@+id/settings"
            android:layout_width="200dp"
            android:layout_height="200dp"
            app:cardElevation="10dp"
            app:cardUseCompatPadding="true"
            android:clickable="true"
            android:focusable="true"
            android:foreground="?attr/selectableItemBackground"
            app:cardCornerRadius="20dp">
            <LinearLayout
                android:layout_width="match_parent"
                android:layout_height="match_parent"
                android:gravity="center">
                <TextView
                    android:layout_width="wrap_content"
                    android:layout_height="wrap_content"
                    android:padding="10dp"
                    android:text="Settings"
                    android:textSize="30dp"
                    />
            </LinearLayout>
        </androidx.cardview.widget.CardView>
        <androidx.cardview.widget.CardView
            android:id="@+id/setOperatorPn_No"
            android:layout_width="200dp"
            android:layout_height="200dp"
            app:cardElevation="10dp"
            app:cardUseCompatPadding="true"
            android:clickable="true"
            android:focusable="true"
            android:foreground="?attr/selectableItemBackground"
            app:cardCornerRadius="20dp">
            <LinearLayout
                android:layout_width="match_parent"
                android:layout_height="match_parent"
                android:gravity="center">
                <TextView
                    android:layout_width="wrap_content"
                    android:layout_height="wrap_content"
                    android:padding="10dp"
                    android:textAlignment="center"
                    android:text="Set Operator Ph.NO"
                    android:textSize="30dp"
                    />
            </LinearLayout>
        </androidx.cardview.widget.CardView>
        <androidx.cardview.widget.CardView
            android:id="@+id/machineInfo"
            android:layout_width="200dp"
            android:layout_height="200dp"
            app:cardElevation="10dp"
            app:cardUseCompatPadding="true"
            android:clickable="true"
            android:focusable="true"
            android:foreground="?attr/selectableItemBackground"
            app:cardCornerRadius="20dp">
            <LinearLayout
                android:layout_width="match_parent"
                android:layout_height="match_parent"
                android:gravity="center">
                <TextView
                    android:layout_width="wrap_content"
                    android:layout_height="wrap_content"
                    android:text="Machine Info"
                    android:padding="10dp"
                    android:textAlignment="center"
                    android:textSize="30dp"
                    />
            </LinearLayout>
        </androidx.cardview.widget.CardView>
    </androidx.appcompat.widget.LinearLayoutCompat>
</ScrollView>
*
* */