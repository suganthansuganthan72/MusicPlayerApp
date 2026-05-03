package com.example.musicplayer;

import androidx.appcompat.app.AppCompatActivity;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.widget.*;

public class MainActivity extends AppCompatActivity {

    Button play, next, prev;
    ImageView songImage;
    TextView songTitle;

    MediaPlayer mediaPlayer;
    int currentSong = 0;

    int[] songs = {
            R.raw.arinthum_ariyamalum,
            R.raw.sms_bgm,
            R.raw.thuli_thuli
    };

    int[] images = {
            R.drawable.arindhumariyamalum,
            R.drawable.sms,
            R.drawable.paiya
    };

    String[] titles = {
            "Arinthum Ariyamalum",
            "SMS BGM",
            "Thuli Thuli"
    };

    boolean isPlaying = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        play = findViewById(R.id.play);
        next = findViewById(R.id.next);
        prev = findViewById(R.id.prev);
        songImage = findViewById(R.id.songImage);
        songTitle = findViewById(R.id.songTitle);

        // Initialize first song
        updateUI();

        play.setOnClickListener(v -> {
            if(mediaPlayer.isPlaying()){
                mediaPlayer.pause();
                play.setText("Play");
                isPlaying = false;
            } else {
                mediaPlayer.start();
                play.setText("Pause");
                isPlaying = true;
            }
        });

        next.setOnClickListener(v -> changeSong(1));
        prev.setOnClickListener(v -> changeSong(-1));
    }

    private void changeSong(int step){
        boolean wasPlaying = mediaPlayer.isPlaying();

        if(mediaPlayer != null){
            mediaPlayer.stop();
            mediaPlayer.release();
        }

        currentSong += step;

        if(currentSong >= songs.length)
            currentSong = 0;
        if(currentSong < 0)
            currentSong = songs.length - 1;

        updateUI();

        // If previous song was playing, start new song automatically
        if(wasPlaying){
            mediaPlayer.start();
            play.setText("Pause");
            isPlaying = true;
        }
    }

    private void updateUI(){
        mediaPlayer = MediaPlayer.create(this, songs[currentSong]);

        songImage.setImageResource(images[currentSong]);
        songTitle.setText(titles[currentSong]);
        play.setText("Play");
        isPlaying = false;
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if(mediaPlayer != null)
            mediaPlayer.release();
    }
}
