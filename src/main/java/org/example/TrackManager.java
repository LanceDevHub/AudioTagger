package org.example;

import org.jaudiotagger.audio.AudioFileIO;

import java.io.File;
import java.util.Scanner;

/**
 * Handles loading audio tracks from the configured directory.
 * Allows the user to select a track and returns it as a Track object.
 */
public class TrackManager {
    private static final String FILEFOLDER = "src/demoTracks";

    /**
     * Displays all available tracks and loads the selected one.
     *
     * @param scanner scanner used for user input
     * @param ui console user interface
     * @return the selected Track or null if loading failed
     */
    public Track getTrack(Scanner scanner, ConsoleUI ui) {
        int choice;

        try {
            File folder = new File(FILEFOLDER);
            File[] files = folder.listFiles();

            if (files == null || files.length == 0) {
                System.out.println("No audio files found.");
                return null;
            }

            System.out.println("=========== AVAILABLE TRACKS ===========");

            // Display all available audio files.
            for (int i = 0; i < files.length; i++) {
                System.out.println((i + 1) + ") " + files[i].getName());
            }

            System.out.print("Select track [1-" + files.length + "]: ");

            choice = ui.getIntInput(scanner);

            if (choice < 1 || choice > files.length) {
                System.out.println("Invalid selection.");
                return null;
            }

            return new Track(AudioFileIO.read(files[choice - 1]));

        } catch (Exception e) {
            System.out.println("Something went wrong: " + e.getMessage());
            return null;
        }
    }

}
