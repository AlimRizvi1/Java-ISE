package com.example.musicfx.service;

import com.example.musicfx.model.Playable;
import com.example.musicfx.model.PlaybackException;
import com.example.musicfx.model.MusicTrack;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;

import java.io.File;

public class AudioPlayer implements Playable {

    private MusicTrack current;
    private MediaPlayer mediaPlayer;

    public void setTrack(MusicTrack t) {
        this.current = t;
        if (mediaPlayer != null) {
            mediaPlayer.stop();
        }
        Media media = new Media(new File(t.getFilePath()).toURI().toString());
        mediaPlayer = new MediaPlayer(media);
    }

    @Override
    public void play() throws PlaybackException {
        if (current == null) throw new PlaybackException("No track selected");
        if (mediaPlayer != null) {
            mediaPlayer.play();
        }
        System.out.println("Playing: " + current.getTitle());
    }

    @Override
    public void pause() {
        if (mediaPlayer != null) {
            mediaPlayer.pause();
        }
        System.out.println("Paused");
    }

    @Override
    public void stop() {
        if (mediaPlayer != null) {
            mediaPlayer.stop();
        }
        System.out.println("Stopped");
    }
}
