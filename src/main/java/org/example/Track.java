package org.example;

import org.jaudiotagger.audio.AudioFile;
import org.jaudiotagger.audio.AudioFileIO;
import org.jaudiotagger.audio.exceptions.CannotWriteException;
import org.jaudiotagger.tag.FieldDataInvalidException;
import org.jaudiotagger.tag.FieldKey;

import java.io.File;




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

    public void setArtist(String artist) {
        try {
            audioFile.getTag().setField(FieldKey.ARTIST, artist);
            audioFile.commit();

        } catch (FieldDataInvalidException e) {
            throw new IllegalArgumentException("Invalid artist name.", e);

        } catch (CannotWriteException e) {
            throw new IllegalStateException("Could not write changes to the audio file.", e);
        }
    }

    public void setAlbum(String album){
        try {
            audioFile.getTag().setField(FieldKey.ALBUM, album);
            audioFile.commit();
        } catch (FieldDataInvalidException e) {
            throw new IllegalArgumentException("Invalid album name.", e);

        } catch (CannotWriteException e) {
            throw new IllegalStateException("Could not write changes to the audio file.", e);
        }
    }

    public void setTitle(String title) {
        try {
            audioFile.getTag().setField(FieldKey.TITLE, title);
            audioFile.commit();
        } catch (FieldDataInvalidException e) {
            throw new IllegalArgumentException("Invalid title name.", e);

        } catch (CannotWriteException e) {
            throw new IllegalStateException("Could not write changes to the audio file.", e);
        }

    }

    public File getFile() {
        return audioFile.getFile();
    }

    public String renameFileByTag() {
        String artist = audioFile.getTag().getFirst(FieldKey.ARTIST);
        String title = audioFile.getTag().getFirst(FieldKey.TITLE);

        if (artist.isBlank() || title.isBlank()) {
            return "Artist and title must be set before renaming.";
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
            return "A file with that name already exists.";

        }

        boolean success = oldFile.renameTo(newFile);

        if (success) {

            try {
                audioFile = AudioFileIO.read(newFile);
            } catch (Exception e) {
                return "Failed to reload file.";
            }

            return "File renamed to: " + newFileName;
        }
        return "Failed to rename file.";
    }
}