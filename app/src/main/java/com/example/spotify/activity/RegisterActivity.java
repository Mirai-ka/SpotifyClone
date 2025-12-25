package com.example.spotify.activity;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;
import com.example.spotify.R;
import com.example.spotify.manager.AuthManager;

public class RegisterActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        Button btnRegisterAction = findViewById(R.id.btn_register_action);
        btnRegisterAction.setOnClickListener(v -> {
            try {
                // Устанавливаем статус авторизации
                AuthManager.getInstance(this).setLoggedIn(true);

                startActivity(new Intent(RegisterActivity.this, ModeSelectionActivity.class));
                finish();
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }
}