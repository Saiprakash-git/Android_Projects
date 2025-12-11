package com.example.mymusic;


import android.media.MediaPlayer;
import android.os.Environment;

import java.io.File;
import java.io.IOException;

public class MusicPlayer {

    private MediaPlayer mediaPlayer;

    public void loadMusic(String songName) {
        File downloadsFolder = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS);
        File musicFile = new File(downloadsFolder, songName);

        if (mediaPlayer != null) {
            mediaPlayer.release();
        }

        mediaPlayer = new MediaPlayer();

        try {
            mediaPlayer.setDataSource(musicFile.getPath());
            mediaPlayer.prepare();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }


    public void playMusic() {
        if (mediaPlayer != null) {
            mediaPlayer.start();
        }
    }

    public void stopMusic() {
        if (mediaPlayer != null) {
            mediaPlayer.pause();
            mediaPlayer.seekTo(0);
        }
    }
}
