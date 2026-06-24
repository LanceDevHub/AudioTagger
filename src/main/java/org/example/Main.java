package org.example;


import org.jaudiotagger.audio.AudioFile;
import org.jaudiotagger.audio.AudioFileIO;
import org.jaudiotagger.audio.exceptions.*;
import org.jaudiotagger.tag.FieldKey;
import org.jaudiotagger.tag.TagException;

import java.util.Objects;
import java.util.logging.Level;
import java.util.logging.LogManager;
import java.util.logging.Logger;


import java.io.File;
import java.io.IOException;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    static final String FILEFOLDER = "C:\\Users\\leona\\Desktop\\music";


    static void printHighlight() {
        System.out.println("********************************************************************");
    }


    static AudioFile getAudioFile(Scanner scanner) {

        try {
            File folder = new File(FILEFOLDER);
            File[] files = folder.listFiles();

            if (files == null || files.length == 0) {
                System.out.println("No audio files found.");
                return null;
            }

            System.out.println("=========== AVAILABLE TRACKS ===========");

            for (int i = 0; i < files.length; i++) {
                System.out.println((i + 1) + ") " + files[i].getName());
            }

            System.out.print("Select track [1-" + files.length + "]: ");
            int choice = scanner.nextInt();
            scanner.nextLine();

            if (choice < 1 || choice > files.length) {
                System.out.println("Invalid selection.");
                return null;
            }

            return AudioFileIO.read(files[choice - 1]);

        } catch (Exception e) {
            System.out.println("Something went wrong: " + e.getMessage());
            return null;
        }
    }



    static boolean getProperties(Scanner scanner, AudioFile audioFile) {
        boolean keepRunning = true;
        boolean quit = false;

        while (keepRunning) {
            System.out.printf("""
                        =========== VIEW TAGS: %s ===========
                        1) Artist   2) Album   3) Title
                        
                        4) Edit Tags
                        5) Open New Track
                        6) Exit
                        
                        """, audioFile.getFile().getName());
            System.out.print("Select an option [1-6]: ");
            int choice = scanner.nextInt();
            scanner.nextLine(); // consume left behind lines/characters
            System.out.println("");

            switch (choice) {
                case 1 -> {
                    String currArtist = audioFile.getTag().getFirst(FieldKey.ARTIST);
                    printHighlight();
                    System.out.printf("Artist of current song is: %s\n", currArtist.isEmpty() ? "not set" : currArtist);
                    printHighlight();
                }

                case 2 -> {
                    String currAlbum = audioFile.getTag().getFirst(FieldKey.ALBUM);
                    printHighlight();
                    System.out.printf("Album of current song is: %s\n", currAlbum.isEmpty() ? "not set" : currAlbum);
                    printHighlight();
                }

                case 3 -> {
                    String currTitle = audioFile.getTag().getFirst(FieldKey.TITLE);
                    printHighlight();
                    System.out.printf("Title of current song is: %s\n", currTitle.isEmpty() ? "not set" : currTitle);
                    printHighlight();
                }

                case 4 -> {
                    return setProperties(scanner, audioFile);
                }

                case 5 -> keepRunning = false;

                case 6 -> {
                    keepRunning = false;
                    quit = true;
                }

                default -> System.out.println("Wrong input given...\n\n");
            }
        }
        return quit;
    }

    static boolean setProperties(Scanner scanner, AudioFile audioFile) {
        boolean keepRunning = true;
        boolean quit = false;

        while (keepRunning) {
            System.out.printf("""
                        =========== EDIT TAGS: %s ===========
                        1) Artist   2) Album   3) Title
                        
                        4) View Tags
                        5) Open New Track
                        6) Exit
                        
                        """, audioFile.getFile().getName());
            System.out.print("Select an option [1-6]: ");
            int choice = scanner.nextInt();
            scanner.nextLine(); // consume left behind lines/characters
            System.out.println("");

            switch (choice) {
                case 1 -> {
                    System.out.print("What's the new Artist?: ");
                    String newArtist = scanner.nextLine();
                    updateTag(audioFile, FieldKey.ARTIST, newArtist);
                }

                case 2 -> {
                    System.out.print("What's the new Album?: ");
                    String newAlbum = scanner.nextLine();
                    updateTag(audioFile, FieldKey.ALBUM, newAlbum);
                }

                case 3 -> {
                    System.out.print("What's the new Title?: ");
                    String newTitle = scanner.nextLine();
                    updateTag(audioFile, FieldKey.TITLE, newTitle);
                }

                case 4 -> {
                    return getProperties(scanner, audioFile);
                }

                case 5 -> keepRunning = false;

                case 6 -> {
                    keepRunning = false;
                    quit = true;
                }

                default -> System.out.println("Wrong input given...");
            }
        }
        return quit;

    }

    static void updateTag(
            AudioFile audioFile,
            FieldKey field,
            String value
    ) {
        try {
            audioFile.getTag().setField(field, value);
            audioFile.commit();

            printHighlight();
            System.out.println("Successfully updated.");
            printHighlight();

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    static boolean modeOfModifying(Scanner scanner, AudioFile audioFile) {
        boolean keepRunning = true;
        boolean quit = false;



        while (keepRunning) {
            System.out.printf("""
                            =========== %s ===========
                            [v] View Tags
                            [e] Edit Tags
                            [n] Open New Track
                            [q] Quit
                            
                            """, audioFile.getFile().getName());
            System.out.print("Choice: ");
            String option = scanner.nextLine();
            switch (option) {
                case "get", "v" -> {
                    keepRunning = false;
                    quit = getProperties(scanner, audioFile);
                }
                case "set", "e" -> {
                    keepRunning = false;
                    quit = setProperties(scanner, audioFile);
                }
                case "newTrack", "n" -> keepRunning = false;
                case "quit", "q" -> quit = true;
                default -> {
                    System.out.println("Wrong input given...");
                }
            }
        }

        return quit;
    }



    static void main(String[] args) {

        LogManager.getLogManager().reset();
        Scanner scanner = new Scanner(System.in);
        boolean quit = false;


        while (!quit) {
            AudioFile audioFile = getAudioFile(scanner);

            if (audioFile == null) {
                System.out.println("Audio file was not found. Try again...");
                continue;
            }

            quit = modeOfModifying(scanner, audioFile);

            if (quit) {
                System.out.println("Program closed.");
                scanner.close();
            }
        }
    }
}
