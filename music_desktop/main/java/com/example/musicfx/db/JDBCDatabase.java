package com.example.musicfx.db;

import com.example.musicfx.model.MusicTrack;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class JDBCDatabase {

    private final String url;

    public JDBCDatabase(String url) {
        this.url = url;
    }

    public void init() throws SQLException {
        try (Connection conn = DriverManager.getConnection(url)) {
            String sql = """
                    CREATE TABLE IF NOT EXISTS tracks(
                        id INTEGER PRIMARY KEY,
                        title TEXT,
                        artist TEXT,
                        path TEXT,
                        duration INTEGER
                    )
                    """;
            conn.createStatement().execute(sql);
        }
    }

    public List<MusicTrack> getAllTracks() throws SQLException {
        List<MusicTrack> list = new ArrayList<>();
        try (Connection conn = DriverManager.getConnection(url);
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery("SELECT * FROM tracks")) {

            while (rs.next()) {
                list.add(new MusicTrack(
                        rs.getInt("id"),
                        rs.getString("title"),
                        rs.getString("artist"),
                        rs.getString("path"),
                        rs.getInt("duration")
                ));
            }
        }
        return list;
    }

    public void addTrack(MusicTrack track) throws SQLException {
        String sql = "INSERT INTO tracks (title, artist, path, duration) VALUES (?, ?, ?, ?)";
        try (Connection conn = DriverManager.getConnection(url);
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, track.getTitle());
            ps.setString(2, track.getArtist());
            ps.setString(3, track.getFilePath());
            ps.setInt(4, track.getDurationSeconds());
            ps.executeUpdate();
        }
    }

    public void deleteTrack(int id) throws SQLException {
        String sql = "DELETE FROM tracks WHERE id = ?";
        try (Connection conn = DriverManager.getConnection(url);
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }
}
