package com.example.musicfx.service;

import com.example.musicfx.model.MusicTrack;

public class PlaybackThread extends Thread {

    private volatile boolean running = true;
    private volatile boolean paused = false;
    private final MusicTrack track;

    public PlaybackThread(MusicTrack track) {
        this.track = track;
    }

    @Override
    public void run() {
        int d = track.getDurationSeconds();
        for (int i = 1; i <= d && running; i++) {
            try {
                while (paused) Thread.sleep(200);

                System.out.println("Playing: " + track.getTitle() + " " + i + "/" + d);
                Thread.sleep(1000);
            }
            catch (Exception e) {
                break;
            }
        }
        System.out.println("Track finished.");
    }

    public void stopPlayback() { running = false; }
    public void pausePlayback() { paused = true; }
    public void resumePlayback() { paused = false; }
}
