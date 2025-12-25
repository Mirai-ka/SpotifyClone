package com.example.spotify.manager;

import android.content.Context;
import android.content.SharedPreferences;

public class AuthManager {
    private static AuthManager instance;
    private SharedPreferences prefs;
    private static final String PREFS_NAME = "auth_prefs";
    private static final String KEY_LOGGED_IN = "logged_in";

    private AuthManager(Context context) {
        prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
    }

    public static AuthManager getInstance(Context context) {
        if (instance == null) instance = new AuthManager(context);
        return instance;
    }

    public boolean isLoggedIn() {
        return prefs.getBoolean(KEY_LOGGED_IN, false);
    }

    public void setLoggedIn(boolean value) {
        prefs.edit().putBoolean(KEY_LOGGED_IN, value).apply();
    }
}
