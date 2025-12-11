    package com.example.androidlifecycle;

    import android.os.Bundle;
    import android.widget.Toast;

    import androidx.appcompat.app.AppCompatActivity;

    public class MainActivity extends AppCompatActivity {
        private static final String TAG = "ActivityLifeCycle";

        @Override
        protected void onCreate(Bundle savedInstanceState) {
            super.onCreate(savedInstanceState);
            setContentView(R.layout.activity_main);
            Toast.makeText(this, TAG + " OnCreate: Created", Toast.LENGTH_SHORT).show();
        }

        @Override
        protected void onStart() {
            super.onStart();
            Toast.makeText(this, TAG + " OnStart: Started", Toast.LENGTH_SHORT).show();
        }

        @Override
        protected void onResume() {
            super.onResume();
            Toast.makeText(this, TAG + " OnResume: Resumed", Toast.LENGTH_SHORT).show();
        }

        @Override
        protected void onPause() {
            super.onPause();
            Toast.makeText(this, TAG + " OnPause: Paused", Toast.LENGTH_SHORT).show();
        }

        @Override
        protected void onStop() {
            super.onStop();
            Toast.makeText(this, TAG + " OnStop: Stopped", Toast.LENGTH_SHORT).show();
        }

        @Override
        protected void onDestroy() {
            super.onDestroy();
            Toast.makeText(this, TAG + " OnDestroy: Destroyed", Toast.LENGTH_SHORT).show();
        }

        @Override
        protected void onRestart() {
            super.onRestart();
            Toast.makeText(this, TAG + " OnRestart: Restarted", Toast.LENGTH_SHORT).show();
        }
    }
