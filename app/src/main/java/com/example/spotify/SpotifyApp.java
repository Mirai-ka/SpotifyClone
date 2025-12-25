package com.example.spotify;

import android.app.Application;

public class SpotifyApp extends Application {

    @Override
    public void onCreate() {
        super.onCreate();

        // Не применяем тему автоматически при запуске приложения
        // Пусть тема применяется только при явном выборе в ModeSelectionActivity
    }
}