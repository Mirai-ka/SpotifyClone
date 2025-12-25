package com.example.spotify.fragment;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import com.example.spotify.R;
import com.example.spotify.adapter.PlaylistAdapter;
import com.example.spotify.model.Playlist;
import java.util.ArrayList;
import java.util.List;

public class ProfileFragment extends Fragment {

    private TextView profileName, profileType, followersCount, followingCount;
    private RecyclerView playlistsRecycler;
    private PlaylistAdapter playlistAdapter;
    private Button editProfileBtn;

    public ProfileFragment() {}

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_profile, container, false);

        initViews(view);
        setupRecyclerView();
        loadProfileData();

        return view;
    }

    private void initViews(View view) {
        profileName = view.findViewById(R.id.profile_name);
        profileType = view.findViewById(R.id.profile_type);
        followersCount = view.findViewById(R.id.followers_count);
        followingCount = view.findViewById(R.id.following_count);
        playlistsRecycler = view.findViewById(R.id.playlists_recycler);
        editProfileBtn = view.findViewById(R.id.btn_edit_profile);

        editProfileBtn.setOnClickListener(v -> {
            // Handle edit profile
        });
    }

    private void setupRecyclerView() {
        playlistsRecycler.setLayoutManager(new LinearLayoutManager(getContext()));
        playlistAdapter = new PlaylistAdapter(getUserPlaylists());
        playlistsRecycler.setAdapter(playlistAdapter);
    }

    private void loadProfileData() {
        profileName.setText("Alex Johnson");
        profileType.setText("Free account");
        followersCount.setText("150");
        followingCount.setText("85");
    }

    private List<Playlist> getUserPlaylists() {
        List<Playlist> playlists = new ArrayList<>();
        playlists.add(new Playlist("Liked Songs", R.drawable.liked_songs));
        playlists.add(new Playlist("Workout Mix", R.drawable.workout_mix));
        playlists.add(new Playlist("Chill Vibes", R.drawable.chill_vibes));
        playlists.add(new Playlist("Road Trip", R.drawable.road_trip));
        return playlists;
    }
}