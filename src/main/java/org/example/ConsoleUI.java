package org.example;

import java.util.Scanner;

/**
 * Handles all console input and output.
 * Displays menus and processes user interaction.
 */
public class ConsoleUI {

    private enum MenuMode {
        VIEW,
        EDIT
    }

    /**
     * Prints a message surrounded by separators to improve readability.
     *
     * @param str message to display
     */
    public void printHighlight(String str) {
        System.out.println("********************************************************************");
        System.out.println(str);
        System.out.println("********************************************************************");
    }

    public String displayTag(String value) {
        return value.isBlank() ? "not set" : value;
    }

    /**
     * Reads an integer from the console and keeps asking until the input is valid.
     *
     * @param scanner scanner used for reading user input
     * @return valid integer entered by the user
     */
    public int getIntInput(Scanner scanner) {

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

    /**
     * Displays the track menu and processes user actions.
     *
     * @param scanner scanner used for reading user input
     * @param track currently selected track
     * @return true if the user wants to exit the program, false otherwise
     */
    public boolean trackMenu(Scanner scanner, Track track) {
        MenuMode mode = MenuMode.VIEW;
        boolean quit = false;

        while (!quit) {

            if (mode == MenuMode.VIEW) {

                System.out.printf("""
                    =========== VIEW TAGS: %s ===========
                    1) Artist   2) Album   3) Title

                    4) Edit Tags
                    5) Open New Track
                    6) Rename File by Tag
                    7) Exit

                    """, track.getFile().getName());

            } else {

                System.out.printf("""
                    =========== EDIT TAGS: %s ===========
                    1) Artist   2) Album   3) Title

                    4) View Tags
                    5) Open New Track
                    6) Rename File by Tag
                    7) Exit

                    """, track.getFile().getName());

            }

            System.out.print("Select an option [1-7]: ");
            int choice = getIntInput(scanner);

            switch (choice) {

                case 1 -> {
                    if (mode == MenuMode.VIEW) {
                        String currArtist = track.getArtist();
                        String message = "Artist of current song is: " + displayTag(currArtist);
                        printHighlight(message);

                    } else {
                        System.out.print("New Artist: ");
                        printHighlight(track.setArtist(scanner.nextLine()));
                    }
                }

                case 2 -> {
                    if (mode == MenuMode.VIEW) {
                        String currAlbum = track.getAlbum();
                        String message = "Album of current song is: " + displayTag(currAlbum);
                        printHighlight(message);

                    } else {
                        System.out.print("New Album: ");
                        printHighlight(track.setAlbum(scanner.nextLine()));
                    }
                }

                case 3 -> {
                    if (mode == MenuMode.VIEW) {
                        String currTitle = track.getTitle();
                        String message = "Title of current song is: " + displayTag(currTitle);
                        printHighlight(message);

                    } else {
                        System.out.print("New Title: ");
                        printHighlight(track.setTitle(scanner.nextLine()));
                    }
                }

                case 4 -> {
                    mode = (mode == MenuMode.VIEW)
                            ? MenuMode.EDIT
                            : MenuMode.VIEW;
                }

                case 5 -> {
                    return false;
                }

                case 6 -> {
                    printHighlight(track.renameFileByTag());
                }

                case 7 -> {
                    return true;
                }

                default -> printHighlight("Invalid option selected.");
            }
        }

        return quit;
    }
}