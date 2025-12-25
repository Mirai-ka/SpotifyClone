package com.example.spotify.activity;

import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.spotify.R;
import com.example.spotify.adapter.PlaylistAdapter;
import com.example.spotify.model.Playlist;
import java.util.ArrayList;
import java.util.List;

public class ProfileActivity extends AppCompatActivity {

    private RecyclerView playlistsRecyclerView;
    private PlaylistAdapter playlistAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        initViews();
        setupRecyclerView();
        loadProfileData();
    }

    private void initViews() {
        playlistsRecyclerView = findViewById(R.id.playlistsRecyclerView);
    }

    private void setupRecyclerView() {
        playlistsRecyclerView.setLayoutManager(new LinearLayoutManager(this));
        playlistAdapter = new PlaylistAdapter(getPlaylistsData(), playlist -> {
            // Handle playlist click
        });
        playlistsRecyclerView.setAdapter(playlistAdapter);
    }

    private void loadProfileData() {
        TextView profileName = findViewById(R.id.profileName);
        TextView profileUrl = findViewById(R.id.profileUrl);
        TextView followersCount = findViewById(R.id.followersCount);
        TextView followingCount = findViewById(R.id.followingCount);

        profileName.setText("Soroushnrz");
        profileUrl.setText("speed.ahore.org/offiginal.com");
        followersCount.setText("778");
        followingCount.setText("245");
    }

    private List<Playlist> getPlaylistsData() {
        List<Playlist> playlists = new ArrayList<>();
        playlists.add(new Playlist("1", "Don't Smile At Me", "Public Playlist", R.drawable.album_billie, "Billie Eilish", 12));
        playlists.add(new Playlist("2", "As It Was", "Public Playlist", R.drawable.cover_safe2, "Harry Styles", 10));
        playlists.add(new Playlist("3", "Super Freaky Girl", "Public Playlist", R.drawable.cover_safe3, "Nicki Minaj", 8));
        playlists.add(new Playlist("4", "Bad Habit", "Public Playlist", R.drawable.album_placeholder, "Steve Lacy", 9));
        playlists.add(new Playlist("5", "Planet Her", "Public Playlist", R.drawable.daily_mix_1, "Doja Cat", 14));
        playlists.add(new Playlist("6", "Sweetest Pie", "Public Playlist", R.drawable.daily_mix_2, "Megan Thee Stallion", 7));
        return playlists;
    }
}