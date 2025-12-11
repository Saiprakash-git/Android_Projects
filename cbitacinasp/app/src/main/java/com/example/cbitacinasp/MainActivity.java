package com.example.cbitacinasp;


import android.content.Intent;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.os.Bundle;
import android.view.View;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Load college website in WebView
        WebView webView = findViewById(R.id.webview);
        webView.setWebViewClient(new WebViewClient());
        webView.getSettings().setJavaScriptEnabled(true);
        webView.loadUrl("https://cbit.ac.in");

        // Roll number display
        TextView rollNumberTextView = findViewById(R.id.roll_number);
        String rollNumber = "1234567890"; // Set your roll number here dynamically if needed
        rollNumberTextView.setText("Roll Number: " + rollNumber);

        // Button to go to ERP page
        Button erpButton = findViewById(R.id.erp_button);
        Button cbitButton = findViewById(R.id.cbit_button);
        erpButton.setOnClickListener(v -> {
        webView.loadUrl("https://erp.cbit.org.in/");
//            Intent intent = new Intent(MainActivity.this, ErpActivity.class);
//            startActivity(intent);  // Launch ERP activity when button is clicked
        });
        cbitButton.setOnClickListener(v -> {
            webView.loadUrl("https://cbit.ac.in");
//            Intent intent = new Intent(MainActivity.this, ErpActivity.class);
//            startActivity(intent);  // Launch ERP activity when button is clicked
        });

        // Copy roll number functionality
        rollNumberTextView.setOnClickListener(v -> {
            ClipboardManager clipboard = (ClipboardManager) getSystemService(CLIPBOARD_SERVICE);
            ClipData clip = ClipData.newPlainText("Roll Number", rollNumber);
            clipboard.setPrimaryClip(clip);
            Toast.makeText(MainActivity.this, "Roll Number Copied!", Toast.LENGTH_SHORT).show();
        });
    }
}
