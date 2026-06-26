# Audio Tag Editor

A simple Java console application for viewing and editing metadata of audio files.

## Features

* Display artist, album and title tags
* Edit metadata of audio files
* Rename audio files based on their artist and title tags
* Select tracks from a local music folder
* Console-based user interface

## Technologies

* Java
* jaudiotagger library

## Project Structure

* **Main** – Starts the application and controls the program flow.
* **ConsoleUI** – Handles all console input and output.
* **TrackManager** – Loads audio files and allows track selection.
* **Track** – Represents an audio file and provides methods for reading and editing metadata.

## Requirements

* Java 17 or newer (or the version required by your project)
* jaudiotagger library

Audio files must be placed inside the `src/demoTracks` directory.

## How to Run

1. Clone the repository.
2. Open the project in your preferred Java IDE.
3. Make sure the `jaudiotagger` dependency is available.
4. Add audio files to `src/demoTracks`.
5. Run the `Main` class.

## Author

Leonard Emter
