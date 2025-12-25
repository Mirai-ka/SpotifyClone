package com.example.spotify.activity;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import com.example.spotify.R;
import com.example.spotify.service.MusicService;

public class MusicPlayerActivity extends AppCompatActivity {

    private ImageView coverImage;
    private TextView titleText, artistText, currentTimeText, totalTimeText;
    private ImageButton playPauseBtn, nextBtn, prevBtn, shuffleBtn, repeatBtn;
    private SeekBar seekBar;
    private boolean isPlaying = true;
    private boolean isShuffled = false;
    private int repeatMode = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_music_player);

        initViews();
        loadSongData();
        setupPlayer();
        startMusicService();
    }

    private void initViews() {
        coverImage = findViewById(R.id.music_cover);
        titleText = findViewById(R.id.music_title);
        artistText = findViewById(R.id.music_artist);
        currentTimeText = findViewById(R.id.current_time);
        totalTimeText = findViewById(R.id.total_time);
        playPauseBtn = findViewById(R.id.btn_play_pause);
        nextBtn = findViewById(R.id.btn_next);
        prevBtn = findViewById(R.id.btn_prev);
        shuffleBtn = findViewById(R.id.btn_shuffle);
        repeatBtn = findViewById(R.id.btn_repeat);
        seekBar = findViewById(R.id.seek_bar);
    }

    private void loadSongData() {
        // Получаем данные из Intent
        Intent intent = getIntent();
        if (intent != null) {
            String title = intent.getStringExtra("song_title");
            String artist = intent.getStringExtra("song_artist");
            int coverResId = intent.getIntExtra("song_cover", R.drawable.album_placeholder);

            if (title != null) titleText.setText(title);
            if (artist != null) artistText.setText(artist);
            coverImage.setImageResource(coverResId);
        }
    }

    private void setupPlayer() {
        playPauseBtn.setOnClickListener(v -> togglePlayPause());
        nextBtn.setOnClickListener(v -> playNext());
        prevBtn.setOnClickListener(v -> playPrevious());

        shuffleBtn.setOnClickListener(v -> toggleShuffle());
        repeatBtn.setOnClickListener(v -> toggleRepeat());

        updateShuffleButton();
        updateRepeatButton();

        seekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                if (fromUser) {
                    updateCurrentTime(progress);
                }
            }

            @Override public void onStartTrackingTouch(SeekBar seekBar) {}
            @Override public void onStopTrackingTouch(SeekBar seekBar) {}
        });
    }

    private void togglePlayPause() {
        if (isPlaying) {
            playPauseBtn.setImageResource(R.drawable.ic_play);
            isPlaying = false;
            stopService(new Intent(this, MusicService.class));
        } else {
            playPauseBtn.setImageResource(R.drawable.ic_pause);
            isPlaying = true;
            startService(new Intent(this, MusicService.class));
        }
    }

    private void toggleShuffle() {
        isShuffled = !isShuffled;
        updateShuffleButton();
    }

    private void toggleRepeat() {
        repeatMode = (repeatMode + 1) % 3;
        updateRepeatButton();
    }

    private void updateShuffleButton() {
        if (isShuffled) {
            shuffleBtn.setColorFilter(ContextCompat.getColor(this, R.color.spotify_green));
        } else {
            shuffleBtn.setColorFilter(ContextCompat.getColor(this, R.color.text_gray));
        }
    }

    private void updateRepeatButton() {
        switch (repeatMode) {
            case 0: // Off
                repeatBtn.setColorFilter(ContextCompat.getColor(this, R.color.text_gray));
                break;
            case 1: // All
            case 2: // One
                repeatBtn.setColorFilter(ContextCompat.getColor(this, R.color.spotify_green));
                break;
        }
    }

    private void updateCurrentTime(int progress) {
        int totalSeconds = 200; // 3:20 в секундах
        int currentSeconds = (progress * totalSeconds) / 100;
        int minutes = currentSeconds / 60;
        int seconds = currentSeconds % 60;
        currentTimeText.setText(String.format("%d:%02d", minutes, seconds));
    }

    private void playNext() {
        // Заглушка для следующей песни
        titleText.setText("Next Song");
        artistText.setText("Next Artist");
        coverImage.setImageResource(R.drawable.cover_safe2);
        seekBar.setProgress(0);
        updateCurrentTime(0);
    }

    private void playPrevious() {
        // Заглушка для предыдущей песни
        titleText.setText("Previous Song");
        artistText.setText("Previous Artist");
        coverImage.setImageResource(R.drawable.cover_safe3);
        seekBar.setProgress(30);
        updateCurrentTime(30);
    }

    private void startMusicService() {
        startService(new Intent(this, MusicService.class));
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        stopService(new Intent(this, MusicService.class));
    }
}