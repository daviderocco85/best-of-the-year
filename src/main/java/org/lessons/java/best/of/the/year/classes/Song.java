package org.lessons.java.best.of.the.year.classes;

import java.io.Serializable;

public class Song implements Serializable {

    private int idSong;
    private String songTitle;
    private String songDescription;

    public Song() {
    }

    public Song(int idSong, String songTitle, String songDescription) {
        this.idSong = idSong;
        this.songTitle = songTitle;
        this.songDescription = songDescription;
    }

    public int getIdSong() {
        return this.idSong;
    }

    public void setIdSong(int idSong) {
        this.idSong = idSong;
    }

    public String getSongTitle() {
        return this.songTitle;
    }

    public void setSongTitle(String songTitle) {
        this.songTitle = songTitle;
    }

    public String getSongDescription() {
        return this.songDescription;
    }

    public void setSongDescription(String songDescription) {
        this.songDescription = songDescription;
    }

}
