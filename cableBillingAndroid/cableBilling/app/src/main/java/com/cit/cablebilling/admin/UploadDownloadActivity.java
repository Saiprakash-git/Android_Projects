package com.cit.cablebilling.admin;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import android.os.Bundle;
import android.util.Base64;
import android.util.Log;
import android.view.MenuItem;
import android.widget.Toast;

import com.cit.cablebilling.FileEncryptorDecryptor;
import com.cit.cablebilling.R;
import com.cit.cablebilling.SplashScreenActivity;
import com.cit.cablebilling.database.BranchCode;
import com.cit.cablebilling.database.PackageDB;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.StringTokenizer;

public class UploadDownloadActivity extends AppCompatActivity {

    static public byte[] key = "qwertyuiopasdfgh".getBytes(); // Convert key to bytes using UTF-8
   static public byte[] iv = "hgfdsapoiuytrewq".getBytes(); // Convert IV to bytes using UTF-8
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_upload_download);

        Toolbar toolbar = (Toolbar) findViewById(R.id.toolBar);
        setSupportActionBar(toolbar);

        if(getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        findViewById(R.id.downloadRoutes).setOnClickListener(view -> {
            File folder = getExternalFilesDir("pc");
            File encryptedFile = new File(folder,"routesDtoA.txt");
            File tempStorageFile = new File(folder,"temproutes.txt");
            if(encryptedFile.exists()) {
            writeTextData(tempStorageFile,"");
            FileEncryptorDecryptor.decryptFile(encryptedFile.getPath(),tempStorageFile.getPath(),key,iv);
            if(tempStorageFile.exists() && tempStorageFile.length() > 0) {
                BranchCode b_code = new BranchCode(getApplicationContext());
                if (b_code.deleteTable()) {
                    ArrayList routelinesdata = SplashScreenActivity.readfile(tempStorageFile);
                    if(routelinesdata.size() > 0 ) {
                        for (Object line : routelinesdata) {
                            String[] linedata = (line.toString()).split(",");
                            if (b_code.insertbranchCode(linedata[0], linedata[1])) {
                                Toast.makeText(getApplicationContext(), "RouteDetails Insertion successful", Toast.LENGTH_SHORT).show();

                            } else {
                                Toast.makeText(getApplicationContext(), "RouteDetails Insertion Failed", Toast.LENGTH_SHORT).show();
                            }
                        }
                        tempStorageFile.delete();
                        encryptedFile.delete();
                    }
                    else{
                        Toast.makeText(getApplicationContext(),"No RouteDetails Found",Toast.LENGTH_SHORT);
                        tempStorageFile.delete();
                    }
                } else {
                    Toast.makeText(this, "Not able to insert route data!", Toast.LENGTH_SHORT).show();
                }
            }

            }
        });
        findViewById(R.id.downloadPackage).setOnClickListener(view -> {
            File folder = getExternalFilesDir("pc");
            File encryptedFile = new File(folder, "pkgDtoA.txt");
            File tempStorageFile = new File(folder, "tempFile.txt");

            if(encryptedFile.exists()) {
                writeTextData(tempStorageFile, "");
                FileEncryptorDecryptor.decryptFile(encryptedFile.getPath(), tempStorageFile.getPath(), key, iv);
                if(tempStorageFile.exists() && tempStorageFile.length() > 0) {
                    PackageDB packageDB = new PackageDB(getApplicationContext());
                    if (packageDB.deleteTable()){
                        readFile(tempStorageFile);

                    } else {
                        Toast.makeText(this, "Not able to insert data!", Toast.LENGTH_SHORT).show();
                    }
                    packageDB.close();
                } else {
                    Toast.makeText(this, "No data found to read!", Toast.LENGTH_SHORT).show();
                }

                tempStorageFile.delete();
                encryptedFile.delete();
            } else {
                Toast.makeText(this, "No data available to read!", Toast.LENGTH_SHORT).show();
            }
        });

   /*     findViewById(R.id.uploadPackage).setOnClickListener(view -> {
            PackageDB packageDB = new PackageDB(getApplicationContext());
            String fileDataText = packageDB.getAllPkgDetails();
            packageDB.close();

            File folder = getExternalFilesDir("pc");
            File tempStorageFile = new File(folder, "tempFile.txt");
            File encryptedFile = new File(folder, "pkgAtoD.txt");

            if (!fileDataText.isEmpty()){
                Log.d("File data", fileDataText);

                writeTextData(tempStorageFile, "");  //creates file with no data if not exists
                writeTextData(encryptedFile, "");  //if file exists clears data
                if(tempStorageFile.exists()  && encryptedFile.exists()) {
                    writeTextData(tempStorageFile, fileDataText);
                    FileEncryptorDecryptor.encryptFile(tempStorageFile.getPath(), encryptedFile.getPath(), key, iv);
                    Toast.makeText(this, "Data successfully sent", Toast.LENGTH_LONG).show();
                } else {
                    Toast.makeText(this, "Not able to send data", Toast.LENGTH_SHORT).show();
                    tempStorageFile.delete();
                    encryptedFile.delete();
                }
            } else {
                Toast.makeText(this, "No packages available!", Toast.LENGTH_SHORT).show();
                tempStorageFile.delete();
                encryptedFile.delete();
            }

            tempStorageFile.delete();
        });*/
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        if(item.getItemId() == android.R.id.home)
            onBackPressed();
        return super.onOptionsItemSelected(item);
    }

    private void insertPackage(String packageRowData) {
        StringTokenizer packageRow = new StringTokenizer(packageRowData, ",");
        ArrayList<String> packageDataDownload = new ArrayList<>();
        StringBuilder str = new StringBuilder();
        while (packageRow.hasMoreTokens()) {
            String data = packageRow.nextToken();
            packageDataDownload.add(data);
            str.append(data).append(" ");
        }
        Log.d("Received Data", str.toString());

        if (packageDataDownload.size() ==5) {  //The column count of data should be equal to 5
            PackageDB packageDB = new PackageDB(getApplicationContext());

                String id = packageDataDownload.get(0);
                String name = packageDataDownload.get(1);
                String code = packageDataDownload.get(2);
                String price = packageDataDownload.get(3);
                String type = packageDataDownload.get(4);

                if (packageDB.insertPackage(id, name, code, price, type))
                    Toast.makeText(getApplicationContext(), "Insertion of Data Successful", Toast.LENGTH_SHORT).show();

                else {
                    Toast.makeText(getApplicationContext(), "Insertion Unsuccessful!", Toast.LENGTH_SHORT).show();
                }

            packageDB.close();
        } else
            Toast.makeText(getApplicationContext(), "Insertion of data cannot be completed!", Toast.LENGTH_SHORT).show();
    }

    public void readFile(File myfile) {
        FileInputStream fileInputStream = null;
        try {
            fileInputStream = new FileInputStream(myfile);
            BufferedReader myBufferedReader = new BufferedReader(new InputStreamReader(fileInputStream));
            String line;
            while ((line = myBufferedReader.readLine()) != null) {
                Log.d("File data", line);
                insertPackage(line);

            }

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            if (fileInputStream != null) {
                try {
                    fileInputStream.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        }
    }

    public static void writeTextData(File file, String data) {        //Method to write to file
        FileOutputStream fileOutputStream = null;
        try {
            fileOutputStream = new FileOutputStream(file);
            fileOutputStream.write(data.getBytes());
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            if (fileOutputStream != null) {
                try {
                    fileOutputStream.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        }
    }
}