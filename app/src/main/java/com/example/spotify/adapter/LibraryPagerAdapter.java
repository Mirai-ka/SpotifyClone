package com.example.spotify.adapter;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import com.example.spotify.fragment.LibraryPlaylistsFragment;
import com.example.spotify.fragment.LibraryArtistsFragment;
import com.example.spotify.fragment.LibraryAlbumsFragment;

public class LibraryPagerAdapter extends FragmentStateAdapter {

    public LibraryPagerAdapter(@NonNull FragmentActivity fragmentActivity) {
        super(fragmentActivity);
    }

    public LibraryPagerAdapter(@NonNull Fragment fragment) {
        super(fragment);
    }

    @NonNull
    @Override
    public Fragment createFragment(int position) {
        switch (position) {
            case 0:
                return new LibraryPlaylistsFragment();
            case 1:
                return new LibraryArtistsFragment();
            case 2:
                return new LibraryAlbumsFragment();
            default:
                return new LibraryPlaylistsFragment();
        }
    }

    @Override
    public int getItemCount() {
        return 3;
    }
}