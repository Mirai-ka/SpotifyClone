package com.example.spotify.model;

public class Playlist {
    private String id;
    private String name;
    private String description;
    private int coverResId;
    private String creator;
    private int songCount;

    public Playlist(String name, int coverResId) {
        this.name = name;
        this.coverResId = coverResId;
    }

    public Playlist(String id, String name, String description, int coverResId, String creator, int songCount) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.coverResId = coverResId;
        this.creator = creator;
        this.songCount = songCount;
    }

    // Getters
    public String getId() { return id; }
    public String getName() { return name; }
    public String getDescription() { return description; }
    public int getCoverResId() { return coverResId; }
    public String getCreator() { return creator; }
    public int getSongCount() { return songCount; }
}