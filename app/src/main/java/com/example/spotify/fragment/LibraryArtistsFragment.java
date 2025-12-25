package com.example.spotify.fragment;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.example.spotify.R;
import com.example.spotify.adapter.ArtistAdapter;
import com.example.spotify.model.Artist;
import java.util.ArrayList;
import java.util.List;

public class LibraryArtistsFragment extends Fragment {

    private RecyclerView recyclerView;
    private ArtistAdapter adapter;

    public LibraryArtistsFragment() {}

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_library_list, container, false);

        recyclerView = view.findViewById(R.id.recycler_view);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));

        adapter = new ArtistAdapter(getArtists());
        recyclerView.setAdapter(adapter);

        return view;
    }

    private List<Artist> getArtists() {
        List<Artist> artists = new ArrayList<>();
        artists.add(new Artist("1", "The Weeknd", "Canadian singer", R.drawable.artist_weeknd, 45800000, 156));
        artists.add(new Artist("2", "Dua Lipa", "English singer", R.drawable.artist_dua, 32800000, 89));
        artists.add(new Artist("3", "Ed Sheeran", "British artist", R.drawable.artist_ed, 51800000, 201));
        artists.add(new Artist("4", "Billie Eilish", "American singer", R.drawable.artist_billie, 42800000, 134));
        artists.add(new Artist("5", "Drake", "Canadian rapper", R.drawable.artist_drake, 65800000, 245));
        return artists;
    }
}