package com.example.spotify.fragment;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.example.spotify.R;
import com.example.spotify.adapter.PlaylistAdapter;
import com.example.spotify.model.Playlist;
import java.util.ArrayList;
import java.util.List;

public class LibraryPlaylistsFragment extends Fragment {

    private RecyclerView recyclerView;
    private PlaylistAdapter adapter;

    public LibraryPlaylistsFragment() {}

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_library_list, container, false);

        recyclerView = view.findViewById(R.id.recycler_view);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));

        adapter = new PlaylistAdapter(getPlaylists());
        recyclerView.setAdapter(adapter);

        return view;
    }

    private List<Playlist> getPlaylists() {
        List<Playlist> playlists = new ArrayList<>();
        playlists.add(new Playlist("Liked Songs", R.drawable.liked_songs));
        playlists.add(new Playlist("My Playlist #1", R.drawable.playlist_1));
        playlists.add(new Playlist("Chill Mix", R.drawable.chill_mix));
        playlists.add(new Playlist("Workout", R.drawable.workout));
        return playlists;
    }
}