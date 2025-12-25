package com.example.spotify.model;

public class Artist {
    private String id;
    private String name;
    private String bio;
    private int photoResId;
    private int followers;
    private int following;

    // Конструктор с int для photoResId
    public Artist(String id, String name, String bio, int photoResId, int followers, int following) {
        this.id = id;
        this.name = name;
        this.bio = bio;
        this.photoResId = photoResId;
        this.followers = followers;
        this.following = following;
    }

    // Конструктор для простого использования (только имя и фото)
    public Artist(String name, int photoResId) {
        this.name = name;
        this.photoResId = photoResId;
    }

    // Геттеры
    public String getId() { return id; }
    public String getName() { return name; }
    public String getBio() { return bio; }
    public int getPhotoResId() { return photoResId; }
    public int getFollowers() { return followers; }
    public int getFollowing() { return following; }
}