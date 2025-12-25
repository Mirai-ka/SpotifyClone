package com.example.spotify.activity;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.spotify.R;
import com.example.spotify.adapter.SongAdapter;
import com.example.spotify.model.Artist;
import com.example.spotify.model.Song;
import java.util.ArrayList;
import java.util.List;

public class ArtistActivity extends AppCompatActivity {

    private RecyclerView songsRecyclerView;
    private SongAdapter songAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_artist);

        initViews();
        setupRecyclerView();
        loadArtistData();
    }

    private void initViews() {
        songsRecyclerView = findViewById(R.id.songsRecyclerView);
        ImageView backBtn = findViewById(R.id.backBtn);
        backBtn.setOnClickListener(v -> finish());
    }

    private void setupRecyclerView() {
        songsRecyclerView.setLayoutManager(new LinearLayoutManager(this));
        songAdapter = new SongAdapter(getArtistSongs(), song -> {
            // Переход в MusicPlayerActivity при нажатии на песню
            Intent intent = new Intent(ArtistActivity.this, MusicPlayerActivity.class);
            intent.putExtra("song_title", song.getTitle());
            intent.putExtra("song_artist", song.getArtist());
            intent.putExtra("song_cover", song.getCoverResId());
            startActivity(intent);
        });
        songsRecyclerView.setAdapter(songAdapter);
    }

    private void loadArtistData() {
        Artist artist = new Artist("1", "Billie Eilish",
                "American singer and songwriter known for her unique style and haunting vocals.",
                R.drawable.artist_billie, 77800000, 245);

        TextView artistName = findViewById(R.id.artistName);
        TextView followersCount = findViewById(R.id.followersCount);
        TextView followingCount = findViewById(R.id.followingCount);
        TextView artistBio = findViewById(R.id.artistBio);

        artistName.setText(artist.getName());
        followersCount.setText(formatNumber(artist.getFollowers()));
        followingCount.setText(formatNumber(artist.getFollowing()));
        artistBio.setText(artist.getBio());
    }

    private String formatNumber(int number) {
        if (number >= 1000000) {
            return (number / 1000000) + "M";
        } else if (number >= 1000) {
            return (number / 1000) + "K";
        }
        return String.valueOf(number);
    }

    private List<Song> getArtistSongs() {
        List<Song> songs = new ArrayList<>();
        songs.add(new Song("1", "Bad Guy", "Billie Eilish", "When We All Fall Asleep", "3:14", R.drawable.album_billie, ""));
        songs.add(new Song("2", "Therefore I Am", "Billie Eilish", "Happier Than Ever", "2:54", R.drawable.cover_safe2, ""));
        songs.add(new Song("3", "My Future", "Billie Eilish", "Happier Than Ever", "3:30", R.drawable.cover_safe3, ""));
        songs.add(new Song("4", "Everything I Wanted", "Billie Eilish", "Single", "4:05", R.drawable.album_placeholder, ""));
        return songs;
    }
}