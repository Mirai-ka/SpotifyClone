package com.example.spotify.activity;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;
import com.example.spotify.R;

public class ModeSelectionActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_mode_selection);

        Button btnFree = findViewById(R.id.btn_free_mode);
        Button btnPremium = findViewById(R.id.btn_premium_mode);

        btnFree.setOnClickListener(v -> {
            try {
                startActivity(new Intent(this, MainActivity.class));
                finish();
            } catch (Exception e) {
                e.printStackTrace();
            }
        });

        btnPremium.setOnClickListener(v -> {
            try {
                startActivity(new Intent(this, MainActivity.class));
                finish();
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }
}