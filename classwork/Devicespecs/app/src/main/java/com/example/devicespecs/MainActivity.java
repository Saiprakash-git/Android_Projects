package com.example.devicespecs;
import android.os.Build;
import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class DeviceSpecsActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Find TextViews to display device information
        TextView manufacturerTextView = findViewById(R.id.manufacturerTextView);
        TextView modelTextView = findViewById(R.id.modelTextView);
        TextView androidVersionTextView = findViewById(R.id.androidVersionTextView);
        TextView screenSizeTextView = findViewById(R.id.screenSizeTextView);
        TextView resolutionTextView = findViewById(R.id.resolutionTextView);

        // Get device information using Build class
        String manufacturer = Build.MANUFACTURER;
        String model = Build.MODEL;
        String androidVersion = Build.VERSION.RELEASE;
        int screenSize = getResources().getConfiguration().screenLayout &
                android.content.res.Configuration.SCREENLAYOUT_SIZE_MASK;
        String screenSizeStr = getScreenSizeName(screenSize);
        int screenWidth = getResources().getDisplayMetrics().widthPixels;
        int screenHeight = getResources().getDisplayMetrics().heightPixels;

        // Set the retrieved information to TextViews
        manufacturerTextView.setText("Manufacturer: " + manufacturer);
        modelTextView.setText("Model: " + model);
        androidVersionTextView.setText("Android Version: " + androidVersion);
        screenSizeTextView.setText("Screen Size: " + screenSizeStr);
        resolutionTextView.setText("Resolution: " + screenWidth + "x" + screenHeight);
    }

    // Helper method to convert screen size constant to a readable string
    private String getScreenSizeName(int screenSize) {
        switch (screenSize) {
            case android.content.res.Configuration.SCREENLAYOUT_SIZE_SMALL:
                return "Small";
            case android.content.res.Configuration.SCREENLAYOUT_SIZE_NORMAL:
                return "Normal";
            case android.content.res.Configuration.SCREENLAYOUT_SIZE_LARGE:
                return "Large";
            case android.content.res.Configuration.SCREENLAYOUT_SIZE_XLARGE:
                return "XLarge";
            default:
                return "Unknown";
        }
    }
}
