package com.example.spotify.activity;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;
import com.example.spotify.R;

public class AuthActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_auth);

        Button btnLogin = findViewById(R.id.btn_login);
        Button btnRegister = findViewById(R.id.btn_register);

        btnLogin.setOnClickListener(v -> {
            try {
                startActivity(new Intent(AuthActivity.this, LoginActivity.class));
            } catch (Exception e) {
                e.printStackTrace();
            }
        });

        btnRegister.setOnClickListener(v -> {
            try {
                startActivity(new Intent(AuthActivity.this, RegisterActivity.class));
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }
}