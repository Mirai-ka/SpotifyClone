package com.example.spotify.model;

public class Album {
    private String id;
    private String name;
    private String artist;
    private String year;
    private int coverResId;
    private int songCount;

    public Album(String name, int coverResId) {
        this.name = name;
        this.coverResId = coverResId;
    }

    public Album(String id, String name, String artist, String year, int coverResId, int songCount) {
        this.id = id;
        this.name = name;
        this.artist = artist;
        this.year = year;
        this.coverResId = coverResId;
        this.songCount = songCount;
    }

    // Getters
    public String getId() { return id; }
    public String getName() { return name; }
    public String getArtist() { return artist; }
    public String getYear() { return year; }
    public int getCoverResId() { return coverResId; }
    public int getSongCount() { return songCount; }
}