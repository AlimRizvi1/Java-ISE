package com.example.musicfx.model;

import java.util.ArrayList;
import java.util.Vector;

public class Playlist {
    protected String name;
    protected ArrayList<MusicTrack> tracks = new ArrayList<>();

    public Playlist(String name) {
        this.name = name;
    }

    public void addTrack(MusicTrack t) {
        tracks.add(t);
    }

    public MusicTrack[] toArray() {
        return tracks.toArray(new MusicTrack[0]);
    }

    public Vector<MusicTrack> toVector() {
        return new Vector<>(tracks);
    }
}
