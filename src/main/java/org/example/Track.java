package org.example;

import org.jaudiotagger.audio.AudioFile;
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
}