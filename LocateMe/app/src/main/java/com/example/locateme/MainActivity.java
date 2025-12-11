package com.example.locateme;

import android.os.Bundle;
import android.util.Log;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.firestore.FirebaseFirestore;

import java.util.HashMap;
import java.util.Map;
import com.google.firebase.FirebaseApp;

public class MainActivity extends AppCompatActivity {

    // Declare Firestore instance
    private FirebaseFirestore db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Initialize Firebase
        FirebaseApp.initializeApp(this);  // Make sure Firebase is initialized

        // Initialize Firestore
        db = FirebaseFirestore.getInstance();

        // Example: Add data to Firestore
        addOrganizationData();
    }

    private void addOrganizationData() {
        // Create an organization document with geofence details
        Map<String, Object> orgData = new HashMap<>();
        orgData.put("name", "ABC Corp");
        orgData.put("geofence", new HashMap<String, Object>() {{
            put("latitude", 37.7749);
            put("longitude", -122.4194);
            put("radius", 500);
        }});

        // Add the organization to Firestore
        db.collection("organizations")
                .add(orgData)
                .addOnSuccessListener(documentReference -> {
                    // Handle success
                    Log.d("Firebase", "DocumentSnapshot added with ID: " + documentReference.getId());
                })
                .addOnFailureListener(e -> {
                    // Handle failure
                    Log.w("Firebase", "Error adding document", e);
                });
    }
}

