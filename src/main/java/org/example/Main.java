package org.example;


import java.util.Scanner;
import java.util.logging.LogManager;


public class Main {




    static void main(String[] args) {

        ConsoleUI ui = new ConsoleUI();
        TrackManager trackManager = new TrackManager();
        LogManager.getLogManager().reset();
        Scanner scanner = new Scanner(System.in);
        boolean quit = false;



        while (!quit) {
            Track track = trackManager.getTrack(scanner, ui);

            if (track == null) {
                System.out.println("Audio file was not found. Try again...");
                continue;
            }

            quit = ui.trackMenu(scanner, track);
        }

        scanner.close();
        System.out.println("Program closed.");
    }
}
