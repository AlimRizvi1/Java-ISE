package com.example.musicfx.utils;

import com.example.musicfx.model.MusicTrack;
import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class FileIO {

    public static List<MusicTrack> loadCSV(File f) throws IOException {
        List<MusicTrack> list = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(f))) {
            String line;

            while ((line = br.readLine()) != null) {
                String[] p = line.split(",");

                list.add(new MusicTrack(
                        Integer.parseInt(p[0]),
                        p[1],
                        p[2],
                        p[3],
                        Integer.parseInt(p[4])
                ));
            }
        }
        return list;
    }
}
