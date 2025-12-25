package com.example.spotify.model;

public class Song {
    private String id;
    private String title;
    private String artist;
    private String album;
    private String duration;
    private int coverResId;
    private String audioUrl;

    // Полный конструктор
    public Song(String id, String title, String artist, String album,
                String duration, int coverResId, String audioUrl) {
        this.id = id;
        this.title = title;
        this.artist = artist;
        this.album = album;
        this.duration = duration;
        this.coverResId = coverResId;
        this.audioUrl = audioUrl;
    }

    // Упрощенный конструктор для обратной совместимости
    public Song(String title, String artist, int coverResId) {
        this.title = title;
        this.artist = artist;
        this.coverResId = coverResId;
    }

    // Геттеры
    public String getId() { return id; }
    public String getTitle() { return title; }
    public String getArtist() { return artist; }
    public String getAlbum() { return album; }
    public String getDuration() { return duration; }
    public int getCoverResId() { return coverResId; }
    public String getAudioUrl() { return audioUrl; }
}