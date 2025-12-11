package com.example.locateme;


import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.biometric.BiometricManager;
import androidx.biometric.BiometricPrompt;
import androidx.core.content.ContextCompat;

import java.util.concurrent.Executor;

public class BiometricAuthActivity extends AppCompatActivity {
//biometric code from mainactivity:
    //BiometricManager biometricManager = BiometricManager.from(this);
//        switch (biometricManager.canAuthenticate(BiometricManager.Authenticators.BIOMETRIC_STRONG | BiometricManager.Authenticators.DEVICE_CREDENTIAL)) {
//            case BiometricManager.BIOMETRIC_SUCCESS:
//                // Biometric authentication is available
//                break;
//            case BiometricManager.BIOMETRIC_ERROR_NO_HARDWARE:
//                // No biometric hardware, handle accordingly
//                Toast.makeText(this, "No biometric hardware available", Toast.LENGTH_SHORT).show();
//                break;
//            case BiometricManager.BIOMETRIC_ERROR_HW_UNAVAILABLE:
//                // Biometric hardware unavailable, handle accordingly
//                Toast.makeText(this, "Biometric hardware is unavailable", Toast.LENGTH_SHORT).show();
//                break;
//            case BiometricManager.BIOMETRIC_ERROR_NONE_ENROLLED:
//                // No biometrics enrolled, prompt user to set up biometrics
//                Toast.makeText(this, "No biometrics enrolled", Toast.LENGTH_SHORT).show();
//                break;
//        }
//
//        // Step 3: Set up the authentication callback
//        Executor executor = ContextCompat.getMainExecutor(this);
//        BiometricPrompt.AuthenticationCallback callback = new BiometricPrompt.AuthenticationCallback() {
//            @Override
//            public void onAuthenticationSucceeded(BiometricPrompt.AuthenticationResult result) {
//                super.onAuthenticationSucceeded(result);
//                // Authentication was successful, proceed to next step
//                Toast.makeText(MainActivity.this, "Authentication succeeded", Toast.LENGTH_SHORT).show();
//                // Example: Mark attendance or proceed to another activity
//            }
//
//            @Override
//            public void onAuthenticationFailed() {
//                super.onAuthenticationFailed();
//                // Handle failed authentication
//                Toast.makeText(MainActivity.this, "Authentication failed", Toast.LENGTH_SHORT).show();
//            }
//        };
//
//        // Step 4: Set up the BiometricPrompt instance
//        BiometricPrompt biometricPrompt = new BiometricPrompt(MainActivity.this, executor, callback);
//
//        // Step 5: Set up the prompt info (UI details)
//        BiometricPrompt.PromptInfo promptInfo = new BiometricPrompt.PromptInfo.Builder()
//                .setTitle("Biometric Authentication")
//                .setSubtitle("Authenticate using your biometrics")
//                .setNegativeButtonText("Cancel")
//                .build();
//
//        // Step 6: Trigger authentication on button click
//        authButton.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View view) {
//                // Show the biometric prompt when the user presses the button
//                biometricPrompt.authenticate(promptInfo);
//            }
//        });
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_biometric_auth); // Reference to your layout XML

        // Step 1: Check if biometric authentication is available
        BiometricManager biometricManager = BiometricManager.from(this);
        switch (biometricManager.canAuthenticate(BiometricManager.Authenticators.BIOMETRIC_STRONG | BiometricManager.Authenticators.DEVICE_CREDENTIAL)) {
            case BiometricManager.BIOMETRIC_SUCCESS:
                // Device supports biometric authentication, continue setup
                break;
            case BiometricManager.BIOMETRIC_ERROR_NO_HARDWARE:
                // Device doesn't have biometric hardware
                // You can show a message to the user
                break;
            case BiometricManager.BIOMETRIC_ERROR_HW_UNAVAILABLE:
                // Biometric hardware is unavailable, handle the error
                break;
            case BiometricManager.BIOMETRIC_ERROR_NONE_ENROLLED:
                // User hasn't enrolled any biometric credentials (fingerprints, etc.)
                // Guide user to enroll biometric in device settings
                break;
        }

        // Step 2: Set up the executor for handling authentication callbacks
        Executor executor = ContextCompat.getMainExecutor(this);

        // Step 3: Set up the authentication callback
        BiometricPrompt.AuthenticationCallback callback = new BiometricPrompt.AuthenticationCallback() {
            @Override
            public void onAuthenticationSucceeded(@NonNull BiometricPrompt.AuthenticationResult result) {
                super.onAuthenticationSucceeded(result);
                // Handle successful authentication
                // e.g., proceed to mark attendance or other functionality
            }

            @Override
            public void onAuthenticationFailed() {
                super.onAuthenticationFailed();
                // Handle failed authentication
            }
        };

        // Step 4: Create a BiometricPrompt instance
        BiometricPrompt biometricPrompt = new BiometricPrompt(BiometricAuthActivity.this, executor, callback);

        // Step 5: Set up the biometric prompt info (UI details)
        BiometricPrompt.PromptInfo promptInfo = new BiometricPrompt.PromptInfo.Builder()
                .setTitle("Biometric Authentication")
                .setSubtitle("Authenticate using your biometrics")
                .setNegativeButtonText("Cancel")
                .build();

        // Step 6: Trigger the biometric prompt when appropriate (e.g., a button click or automatically on activity start)
        biometricPrompt.authenticate(promptInfo);
    }
}

