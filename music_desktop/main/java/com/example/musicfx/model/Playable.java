package com.example.musicfx.model;

public interface Playable {
    void play() throws PlaybackException;
    void pause();
    void stop();
}
