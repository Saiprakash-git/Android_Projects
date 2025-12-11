package com.example.mymusic;
import android.Manifest;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.util.Log;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import java.io.File;
import java.io.FileFilter;
import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    private ListView playlistView;
    private Button playButton, stopButton;
    private MusicPlayer musicPlayer;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        playlistView = findViewById(R.id.playlist);
        playButton = findViewById(R.id.playButton);
        stopButton = findViewById(R.id.stopButton);

        musicPlayer = new MusicPlayer();

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
            if (ContextCompat.checkSelfPermission(
                    this,
                    Manifest.permission.READ_EXTERNAL_STORAGE
            ) != PackageManager.PERMISSION_GRANTED) {
                ActivityCompat.requestPermissions(
                        this,
                        new String[]{Manifest.permission.READ_EXTERNAL_STORAGE},
                        1
                );
            } else {
                loadMusic();
            }
        } else {
            loadMusic();
        }

        playButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                musicPlayer.playMusic();
            }
        });

        stopButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                musicPlayer.stopMusic();
            }
        });
    }

    private void loadMusic() {
        ArrayList<String> musicList = new ArrayList<>();
        File musicFolder = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_MUSIC);

        File[] files = musicFolder.listFiles(new FileFilter() {
            @Override
            public boolean accept(File file) {
                // Filter only audio files with extensions .mp3 and .mp4
                return file.isFile() && (file.getName().endsWith(".mp3") || file.getName().endsWith(".mp4"));
            }
        });


        if (files != null) {
            for (File file : files) {
                musicList.add(file.getName());
            }
        }

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_list_item_1,
                musicList
        );
        playlistView.setAdapter(adapter);

        playlistView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> adapterView, View view, int position, long id) {
                String selectedSong = musicList.get(position);
                musicPlayer.loadMusic(selectedSong);
                Toast.makeText(MainActivity.this, "Playing: " + selectedSong, Toast.LENGTH_SHORT).show();
            }
        });
    }

}
