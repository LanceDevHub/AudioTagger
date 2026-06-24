package org.example;


import org.jaudiotagger.audio.AudioFile;
import org.jaudiotagger.audio.AudioFileIO;
import org.jaudiotagger.tag.FieldKey;

import java.io.File;
import java.util.Scanner;
import java.util.logging.LogManager;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    static final String FILEFOLDER = "C:\\Users\\leona\\Desktop\\music";

    enum MenuMode {
        VIEW,
        EDIT
    }


    static void printHighlight(String str) {
        System.out.println("********************************************************************");
        System.out.println(str);
        System.out.println("********************************************************************");
    }

    static String displayTag(String value) {
        return value.isBlank() ? "not set" : value;
    }

    static int getIntInput(Scanner scanner) {

        while (true) {

            if (!scanner.hasNextInt()) {
                System.out.print("Please enter a number: ");
                scanner.nextLine(); // remove invalid input
                continue;
            }

            int value = scanner.nextInt(); // consume newline
            scanner.nextLine();

            return value;
        }
    }


    static AudioFile getAudioFile(Scanner scanner) {
        int choice;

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

            choice = getIntInput(scanner);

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

    static boolean trackMenu(Scanner scanner, AudioFile audioFile) {

        MenuMode mode = MenuMode.VIEW;
        boolean quit = false;

        while (!quit) {

            if (mode == MenuMode.VIEW) {

                assert audioFile != null;
                System.out.printf("""
                    =========== VIEW TAGS: %s ===========
                    1) Artist   2) Album   3) Title

                    4) Edit Tags
                    5) Open New Track
                    6) Rename File by Tag
                    7) Exit

                    """, audioFile.getFile().getName());

            } else {

                assert audioFile != null;
                System.out.printf("""
                    =========== EDIT TAGS: %s ===========
                    1) Artist   2) Album   3) Title

                    4) View Tags
                    5) Open New Track
                    6) Rename File by Tag
                    7) Exit

                    """, audioFile.getFile().getName());

            }

            System.out.print("Select an option [1-7]: ");
            int choice = getIntInput(scanner);

            switch (choice) {

                case 1 -> {
                    if (mode == MenuMode.VIEW) {
                        String currArtist = audioFile.getTag().getFirst(FieldKey.ARTIST);
                        String message = "Artist of current song is: " + displayTag(currArtist);
                        printHighlight(message);

                    } else {
                        System.out.print("New Artist: ");
                        updateTag(audioFile,
                                FieldKey.ARTIST,
                                scanner.nextLine());
                    }
                }

                case 2 -> {
                    if (mode == MenuMode.VIEW) {
                        String currAlbum = audioFile.getTag().getFirst(FieldKey.ALBUM);
                        String message = "Album of current song is: " + displayTag(currAlbum);
                        printHighlight(message);

                    } else {
                        System.out.print("New Album: ");
                        updateTag(audioFile,
                                FieldKey.ALBUM,
                                scanner.nextLine());
                    }
                }

                case 3 -> {
                    if (mode == MenuMode.VIEW) {
                        String currTitle = audioFile.getTag().getFirst(FieldKey.TITLE);
                        String message = "Title of current song is: " + displayTag(currTitle);
                        printHighlight(message);

                    } else {
                        System.out.print("New Title: ");
                        updateTag(audioFile,
                                FieldKey.TITLE,
                                scanner.nextLine());
                    }
                }

                case 4 -> {
                    mode = (mode == MenuMode.VIEW)
                            ? MenuMode.EDIT
                            : MenuMode.VIEW;
                }

                case 5 -> {
                    return false; // open new track
                }

                case 6 -> {
                    audioFile = renameFileByTag(audioFile); // rename file by Tag
                }

                case 7 -> {
                    return true; // quit
                }

                default -> printHighlight("Invalid option selected.");
            }
        }

        return quit;
    }


    static AudioFile renameFileByTag(AudioFile audioFile) {
        String artist = audioFile.getTag().getFirst(FieldKey.ARTIST);
        String title = audioFile.getTag().getFirst(FieldKey.TITLE);

        if (artist.isBlank() || title.isBlank()) {
            printHighlight("Artist and title must be set before renaming.");
            return audioFile;
        }

        // Windows does not accept those symbols
        artist = artist.replaceAll("[\\\\/:*?\"<>|]", "");
        title = title.replaceAll("[\\\\/:*?\"<>|]", "");

        File oldFile = audioFile.getFile();

        String extension =
                oldFile.getName().substring(oldFile.getName().lastIndexOf('.'));


        String newFileName = artist + " - " + title + extension;

        File newFile = new File(
                oldFile.getParent(),
                newFileName
        );

        if (newFile.exists()) {
            printHighlight("A file with that name already exists.");
            return audioFile;
        }

        boolean success = oldFile.renameTo(newFile);

        if (success) {
            printHighlight("File renamed to: " + newFileName);

            try {
                return AudioFileIO.read(newFile);
            } catch (Exception e) {
                printHighlight("Failed to reload file: " + e.getMessage());
                return audioFile;
            }
        }

        return audioFile;
    }


    static void updateTag(
            AudioFile audioFile,
            FieldKey field,
            String value
    ) {
        try {
            audioFile.getTag().setField(field, value);
            audioFile.commit();

            printHighlight("Successfully updated.");

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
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

            quit = trackMenu(scanner, audioFile);

            if (quit) {
                System.out.println("Program closed.");
                scanner.close();
            }
        }
    }
}
