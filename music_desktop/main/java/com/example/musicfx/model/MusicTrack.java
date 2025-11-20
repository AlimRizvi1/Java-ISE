package com.example.musicfx.model;

public class MusicTrack implements Playable {

    private final int id;          
    private String title;
    private String artist;
    private String filePath;
    private int durationSeconds;

    public MusicTrack(int id, String title, String artist, String filePath, int durationSeconds) {
        this.id = id;
        this.title = title;
        this.artist = artist;
        this.filePath = filePath;
        this.durationSeconds = durationSeconds;
    }

    public int getId() { return id; }
    public String getTitle() { return title; }
    public String getArtist() { return artist; }
    public String getFilePath() { return filePath; }
    public int getDurationSeconds() { return durationSeconds; }

    @Override
    public String toString() {
        return title + " - " + artist + " (" + durationSeconds + "s)";
    }

    @Override
    public void play() throws PlaybackException {
        System.out.println("Playing track: " + getTitle());
    }

    @Override
    public void pause() {
        System.out.println("Paused track: " + getTitle());
    }

    @Override
    public void stop() {
        System.out.println("Stopped track: " + getTitle());
    }
}