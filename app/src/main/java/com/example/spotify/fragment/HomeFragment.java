package com.example.spotify.fragment;

import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.example.spotify.R;
import com.example.spotify.activity.MusicPlayerActivity;
import com.example.spotify.adapter.SongAdapter;
import com.example.spotify.model.Song;
import java.util.ArrayList;
import java.util.List;

public class HomeFragment extends Fragment {

    private RecyclerView recyclerView;
    private SongAdapter songAdapter;

    public HomeFragment() {}

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_home, container, false);

        recyclerView = view.findViewById(R.id.recycler_songs);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));

        // Данные для примера
        List<Song> songList = new ArrayList<>();
        songList.add(new Song("Blinding Lights", "The Weeknd", R.drawable.album_billie));
        songList.add(new Song("Save Your Tears", "The Weeknd", R.drawable.cover_safe2));
        songList.add(new Song("Levitating", "Dua Lipa", R.drawable.cover_safe3));
        songList.add(new Song("Bad Guy", "Billie Eilish", R.drawable.album_placeholder));
        songList.add(new Song("As It Was", "Harry Styles", R.drawable.daily_mix_1));

        songAdapter = new SongAdapter(songList, song -> {
            // Переход к MusicPlayerActivity при нажатии на песню
            Intent intent = new Intent(getContext(), MusicPlayerActivity.class);
            intent.putExtra("song_title", song.getTitle());
            intent.putExtra("song_artist", song.getArtist());
            intent.putExtra("song_cover", song.getCoverResId());
            startActivity(intent);
        });

        recyclerView.setAdapter(songAdapter);
        return view;
    }
}