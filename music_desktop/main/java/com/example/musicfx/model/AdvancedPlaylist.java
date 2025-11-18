package com.example.musicfx.model;

public class AdvancedPlaylist extends Playlist {

    private String owner;

    public AdvancedPlaylist(String name, String owner) {
        super(name);   // super
        this.owner = owner;
    }

    public String getOwner() { return owner; }
}
