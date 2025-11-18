package com.example.musicfx.ui;

import com.example.musicfx.db.JDBCDatabase;
import com.example.musicfx.model.MusicTrack;
import com.example.musicfx.service.PlaybackThread;
import com.example.musicfx.service.AudioPlayer;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.ListView;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import javafx.stage.FileChooser;
import javafx.stage.Stage;
import javafx.util.Duration;

import java.io.File;
import java.sql.SQLException;
import java.util.List;

public class Controller {

    @FXML
    private ListView<MusicTrack> trackList;

    private JDBCDatabase db = new JDBCDatabase("jdbc:sqlite:music.db");
    private PlaybackThread playbackThread;
    private AudioPlayer audioPlayer = new AudioPlayer();

    @FXML
    public void initialize() {
        try {
            db.init();
        } catch (SQLException e) {
            showError(e.getMessage());
        }
    }

    @FXML
    public void loadTracks() {
        try {
            List<MusicTrack> all = db.getAllTracks();
            trackList.getItems().setAll(all);
        } catch (SQLException e) {
            showError(e.getMessage());
        }
    }

    @FXML
    public void playTrack() {
        MusicTrack track = trackList.getSelectionModel().getSelectedItem();
        if (track == null) {
            showError("Select a track");
            return;
        }

        if (playbackThread != null && playbackThread.isAlive())
            playbackThread.stopPlayback();

        audioPlayer.setTrack(track);
        try {
            audioPlayer.play();
        } catch (Exception e) {
            showError("Failed to play track: " + e.getMessage());
        }

        playbackThread = new PlaybackThread(track);
        playbackThread.start();
    }

    @FXML
    public void pauseTrack() {
        try {
            audioPlayer.pause();
        } catch (Exception e) {
            showError("Failed to pause: " + e.getMessage());
        }
        if (playbackThread != null)
            playbackThread.pausePlayback();
    }

    @FXML
    public void resumeTrack() {
        try {
            audioPlayer.play();
        } catch (Exception e) {
            showError("Failed to resume: " + e.getMessage());
        }
        if (playbackThread != null)
            playbackThread.resumePlayback();
    }

    @FXML
    public void stopTrack() {
        try {
            audioPlayer.stop();
        } catch (Exception e) {
            showError("Failed to stop: " + e.getMessage());
        }
        if (playbackThread != null)
            playbackThread.stopPlayback();
    }

    @FXML
    public void addTrack() {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Select Music File");
        fileChooser.getExtensionFilters().addAll(
                new FileChooser.ExtensionFilter("Audio Files", "*.mp3", "*.wav", "*.flac", "*.aac", "*.ogg")
        );

        Stage stage = (Stage) trackList.getScene().getWindow();
        File selectedFile = fileChooser.showOpenDialog(stage);

        if (selectedFile != null) {
            // Extract title and artist from filename (basic implementation)
            String fileName = selectedFile.getName();
            String title = fileName.substring(0, fileName.lastIndexOf('.'));
            String artist = "Unknown"; // Default, could be enhanced with metadata extraction

            // Extract duration from the media file
            Media media = new Media(selectedFile.toURI().toString());
            MediaPlayer mediaPlayer = new MediaPlayer(media);

            mediaPlayer.setOnReady(() -> {
                Duration d = media.getDuration();
                int durationSeconds = (int) Math.ceil(d.toSeconds());

                try {
                    MusicTrack newTrack = new MusicTrack(0, title, artist, selectedFile.getAbsolutePath(), durationSeconds);
                    db.addTrack(newTrack);

                    // Refresh the list
                    loadTracks();

                    Alert success = new Alert(Alert.AlertType.INFORMATION, "Track added successfully!");
                    success.showAndWait();
                } catch (SQLException e) {
                    showError("Failed to add track: " + e.getMessage());
                }
            });

            mediaPlayer.setOnError(() -> {
                showError("Failed to load media file: " + mediaPlayer.getError().getMessage());
            });
        }
    }

    @FXML
    public void deleteTrack() {
        MusicTrack track = trackList.getSelectionModel().getSelectedItem();
        if (track == null) {
            showError("Select a track to delete");
            return;
        }

        try {
            db.deleteTrack(track.getId());
            loadTracks(); // Refresh the list
            Alert success = new Alert(Alert.AlertType.INFORMATION, "Track deleted successfully!");
            success.showAndWait();
        } catch (SQLException e) {
            showError("Failed to delete track: " + e.getMessage());
        }
    }

    private void showError(String msg) {
        Alert a = new Alert(Alert.AlertType.ERROR, msg);
        a.showAndWait();
    }
}
