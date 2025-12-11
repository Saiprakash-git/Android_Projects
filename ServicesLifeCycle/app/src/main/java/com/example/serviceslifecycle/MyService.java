package com.example.serviceslifecycle;
import android.app.Service;
import android.content.Intent;
import android.os.Binder;
import android.os.IBinder;
import android.util.Log;
import android.widget.Toast;

public class MyService extends Service {

    private static final String TAG = "ServiceExample";
    private final IBinder binder = new MyBinder();
    private String serviceStatus = "Service not started";

    public MyService() {
    }

    @Override
    public void onCreate() {
        super.onCreate();
        serviceStatus = "Service created";
        showToast("Service created");
        Log.i(TAG, "Service created");
    }

    @Override
    public int onStartCommand(Intent intent, int flags, int startId) {
        serviceStatus = "Service started";
        showToast("Service started");
        Log.i(TAG, "Service started");
        return START_STICKY;
    }

    @Override
    public void onDestroy() {
        super.onDestroy();
        serviceStatus = "Service destroyed";
        showToast("Service destroyed");
        Log.i(TAG, "Service destroyed");
    }

    @Override
    public IBinder onBind(Intent intent) {
        showToast("Service Bind");
        return binder;
    }

    public class MyBinder extends Binder {
        MyService getService() {
            return MyService.this;
        }
    }
    @Override
    public boolean onUnbind(Intent intent) {
        showToast("Service unbound");

        return true;
    }
    @Override
    public void onRebind(Intent intent) {
        showToast("Service rebound");
    }

    public String getServiceStatus() {
        return serviceStatus;
    }

    private void showToast(String message) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show();
    }
}
