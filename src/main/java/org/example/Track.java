package org.example;

import org.jaudiotagger.audio.AudioFile;
import org.jaudiotagger.audio.AudioFileIO;
import org.jaudiotagger.audio.exceptions.CannotWriteException;
import org.jaudiotagger.tag.FieldDataInvalidException;
import org.jaudiotagger.tag.FieldKey;

import java.io.File;


/**
 * Represents a single audio track.
 * Provides methods for reading and modifying audio metadata.
 */
public class Track {

    private AudioFile audioFile;

    /**
     * Creates a Track object from an AudioFile.
     *
     * @param audioFile loaded audio file
     */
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

    public String setArtist(String artist) {
        try {
            audioFile.getTag().setField(FieldKey.ARTIST, artist);
            audioFile.commit();
            return "Artist updated successfully.";

        } catch (FieldDataInvalidException e) {
            return "The artist name is invalid.";

        } catch (CannotWriteException e) {
            return "The audio file could not be written.";

        } catch (Exception e) {
            return "An unexpected error occurred while updating the artist.";
        }
    }

    public String setAlbum(String album) {
        try {
            audioFile.getTag().setField(FieldKey.ALBUM, album);
            audioFile.commit();
            return "Album updated successfully.";

        } catch (FieldDataInvalidException e) {
            return "The album name is invalid.";

        } catch (CannotWriteException e) {
            return "The audio file could not be written.";

        } catch (Exception e) {
            return "An unexpected error occurred while updating the album.";
        }
    }

        public String setTitle (String title) {
            try {
                audioFile.getTag().setField(FieldKey.TITLE, title);
                audioFile.commit();
                return "Title updated successfully.";

            } catch (FieldDataInvalidException e) {
                return "The title name is invalid.";

            } catch (CannotWriteException e) {
                return "The audio file could not be written.";

            } catch (Exception e) {
                return "An unexpected error occurred while updating the title.";
            }
        }

        public File getFile () {
            return audioFile.getFile();
        }

        public String renameFileByTag () {
            String artist = audioFile.getTag().getFirst(FieldKey.ARTIST);
            String title = audioFile.getTag().getFirst(FieldKey.TITLE);

            if (artist.isBlank() || title.isBlank()) {
                return "Artist and title must be set before renaming.";
            }

            // Remove characters that are not allowed in Windows filenames.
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
