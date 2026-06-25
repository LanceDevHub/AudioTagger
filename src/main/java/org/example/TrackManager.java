package org.example;

import java.io.File;

public class TrackManager {
    private final File folder;

    public TrackManager(String folder) {
        this.folder = new File(folder);
    }

}
