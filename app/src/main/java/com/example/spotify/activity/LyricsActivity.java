package com.example.spotify.activity;

import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.example.spotify.R;

public class LyricsActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_lyrics);

        TextView lyricsTitle = findViewById(R.id.lyricsTitle);
        TextView lyricsContent = findViewById(R.id.lyricsContent);

        lyricsTitle.setText("Bad Guy");

        String lyrics = "Sleepin' You're On Your Tippy Toes\n" +
                "Crespin' Around Like No One Knows\n" +
                "Think You're So Criminal\n" +
                "Bruises On Both My Knees For You\n" +
                "Don't Say Thank You Or Please\n" +
                "I Do What I Want When I'm Wanting To\n" +
                "My Soul? So Cynical";

        lyricsContent.setText(lyrics);
    }
}