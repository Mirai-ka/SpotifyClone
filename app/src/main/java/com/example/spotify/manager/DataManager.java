package com.example.spotify.manager;

import com.example.spotify.R;
import com.example.spotify.model.Album;
import com.example.spotify.model.Artist;
import com.example.spotify.model.Playlist;
import com.example.spotify.model.Song;
import com.example.spotify.model.Category;
import java.util.ArrayList;
import java.util.List;

public class DataManager {

    private static DataManager instance;

    private DataManager() {}

    public static DataManager getInstance() {
        if (instance == null) {
            instance = new DataManager();
        }
        return instance;
    }

    public List<Song> getPopularSongs() {
        List<Song> songs = new ArrayList<>();
        songs.add(new Song("1", "Blinding Lights", "The Weeknd", "After Hours", "3:20",
                R.drawable.after_hours, ""));
        songs.add(new Song("2", "Save Your Tears", "The Weeknd", "After Hours", "3:35",
                R.drawable.after_hours, ""));
        songs.add(new Song("3", "Levitating", "Dua Lipa", "Future Nostalgia", "3:23",
                R.drawable.future_nostalgia, ""));
        return songs;
    }

    public List<Album> getRecentlyPlayed() {
        List<Album> albums = new ArrayList<>();
        albums.add(new Album("Liked Songs", R.drawable.liked_songs));
        albums.add(new Album("Daily Mix 1", R.drawable.daily_mix_1));
        albums.add(new Album("Release Radar", R.drawable.release_radar));
        albums.add(new Album("Discover Weekly", R.drawable.discover_weekly));
        return albums;
    }

    public List<Album> getMadeForYou() {
        List<Album> albums = new ArrayList<>();
        albums.add(new Album("Daily Mix 2", R.drawable.daily_mix_2));
        albums.add(new Album("Daily Mix 3", R.drawable.daily_mix_3));
        albums.add(new Album("Daily Mix 4", R.drawable.daily_mix_4));
        albums.add(new Album("Daily Mix 5", R.drawable.daily_mix_5));
        return albums;
    }

    public List<Artist> getPopularArtists() {
        List<Artist> artists = new ArrayList<>();
        artists.add(new Artist("The Weeknd", R.drawable.artist_weeknd));
        artists.add(new Artist("Dua Lipa", R.drawable.artist_dua));
        artists.add(new Artist("Ed Sheeran", R.drawable.artist_ed));
        artists.add(new Artist("Billie Eilish", R.drawable.artist_billie));
        return artists;
    }

    public List<Category> getSearchCategories() {
        List<Category> categories = new ArrayList<>();
        categories.add(new Category("Podcasts", R.drawable.category_podcasts));
        categories.add(new Category("Live Events", R.drawable.category_live));
        categories.add(new Category("Made For You", R.drawable.category_made_for_you));
        categories.add(new Category("New Releases", R.drawable.category_new_releases));
        categories.add(new Category("Pop", R.drawable.category_pop));
        categories.add(new Category("Hip-Hop", R.drawable.category_hiphop));
        categories.add(new Category("Rock", R.drawable.category_rock));
        categories.add(new Category("Summer", R.drawable.category_summer));
        return categories;
    }
}