package org.example;

import org.jaudiotagger.audio.AudioFile;
import org.jaudiotagger.audio.AudioFileIO;
import org.jaudiotagger.tag.FieldKey;

import java.io.File;

import static org.example.Main.printHighlight;

public class Track {

    private AudioFile audioFile;

    Track(AudioFile audioFile) {
        this.audioFile = audioFile;
    }

    public String getArtist() {
        return audioFile.getTag().getFirst(FieldKey.ARTIST);
    }

    public String getAlbum() {
        return audioFile.getTag().getFirst(FieldKey.ALBUM);
    }

    public String getTitle() {
        return audioFile.getTag().getFirst(FieldKey.TITLE);
    }

    public void setArtist(String artist) throws Exception {
        audioFile.getTag().setField(FieldKey.ARTIST, artist);
        audioFile.commit();
    }

    public void setAlbum(String album) throws Exception {
        audioFile.getTag().setField(FieldKey.ALBUM, album);
        audioFile.commit();
    }

    public void setTitle(String title) throws Exception {
        audioFile.getTag().setField(FieldKey.TITLE, title);
        audioFile.commit();
    }

    public File getFile() {
        return audioFile.getFile();
    }

    public void renameFileByTag() {
        String artist = audioFile.getTag().getFirst(FieldKey.ARTIST);
        String title = audioFile.getTag().getFirst(FieldKey.TITLE);

        if (artist.isBlank() || title.isBlank()) {
            printHighlight("Artist and title must be set before renaming.");
            return;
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
            return;
        }

        boolean success = oldFile.renameTo(newFile);

        if (success) {
            printHighlight("File renamed to: " + newFileName);

            try {
                audioFile = AudioFileIO.read(newFile);
            } catch (Exception e) {
                printHighlight("Failed to reload file: " + e.getMessage());
            }
        }

    }
}