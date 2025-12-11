package com.cit.cablebilling;
import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import com.cit.cablebilling.admin.AdminLoginActivity;
import com.cit.cablebilling.user.UserLoginActivity;
public class MainActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_main);
        findViewById(R.id.admin).setOnClickListener(v -> {
            startActivity(new Intent(this, AdminLoginActivity.class));

        });
        findViewById(R.id.user).setOnClickListener(v -> {
            startActivity(new Intent(this, UserLoginActivity.class));
            SharedPreferences login = getSharedPreferences("login",MODE_PRIVATE);
        });
        SharedPreferences login = getSharedPreferences("login",MODE_PRIVATE);
        boolean flag =  login.getBoolean("admin", false);
        boolean flag1 =  login.getBoolean("user", false);
        if(flag1 || flag)
            finish();
    }
}