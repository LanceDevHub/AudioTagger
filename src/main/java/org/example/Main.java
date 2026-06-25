package org.example;

import org.jaudiotagger.audio.AudioFileIO;
import java.io.File;
import java.util.Scanner;
import java.util.logging.LogManager;


//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    static final String FILEFOLDER = "src/demoTracks";


    static Track getTrack(Scanner scanner, ConsoleUI ui) {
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








    static void main(String[] args) throws Exception {

        ConsoleUI ui = new ConsoleUI();
        LogManager.getLogManager().reset();
        Scanner scanner = new Scanner(System.in);
        boolean quit = false;



        while (!quit) {
            Track track = getTrack(scanner, ui);

            if (track == null) {
                System.out.println("Audio file was not found. Try again...");
                continue;
            }

            quit = ui.trackMenu(scanner, track);

            if (quit) {
                System.out.println("Program closed.");
                scanner.close();
            }
        }
    }
}
