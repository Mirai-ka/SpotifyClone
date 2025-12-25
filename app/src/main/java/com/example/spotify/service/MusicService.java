package com.example.spotify.service;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import androidx.annotation.Nullable;

public class MusicService extends Service {

    private boolean isPlaying = false;

    @Override
    public void onCreate() {
        super.onCreate();
        isPlaying = true;
    }

    @Override
    public int onStartCommand(Intent intent, int flags, int startId) {
        isPlaying = true;
        return START_STICKY;
    }

    @Override
    public void onDestroy() {
        super.onDestroy();
        isPlaying = false;
    }

    @Nullable
    @Override
    public IBinder onBind(Intent intent) { return null; }
}
