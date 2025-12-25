package com.example.spotify.fragment;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.example.spotify.R;
import com.example.spotify.adapter.AlbumAdapter;
import com.example.spotify.model.Album;
import java.util.ArrayList;
import java.util.List;

public class LibraryAlbumsFragment extends Fragment {

    private RecyclerView recyclerView;
    private AlbumAdapter adapter;

    public LibraryAlbumsFragment() {}

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_library_list, container, false);

        recyclerView = view.findViewById(R.id.recycler_view);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));

        adapter = new AlbumAdapter(getAlbums());
        recyclerView.setAdapter(adapter);

        return view;
    }

    private List<Album> getAlbums() {
        List<Album> albums = new ArrayList<>();
        albums.add(new Album("1", "After Hours", "The Weeknd", "2020", R.drawable.after_hours, 14));
        albums.add(new Album("2", "Future Nostalgia", "Dua Lipa", "2020", R.drawable.cover_safe2, 11));
        albums.add(new Album("3", "÷", "Ed Sheeran", "2017", R.drawable.cover_safe3, 16));
        albums.add(new Album("4", "Happier Than Ever", "Billie Eilish", "2021", R.drawable.happier_than_ever, 16));
        albums.add(new Album("5", "Scorpion", "Drake", "2018", R.drawable.scorpion, 25));
        return albums;
    }
}