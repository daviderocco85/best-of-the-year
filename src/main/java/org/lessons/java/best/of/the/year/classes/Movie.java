package org.lessons.java.best.of.the.year.classes;

import java.io.Serializable;

public class Movie implements Serializable {

    private int idMovie;
    private String movieTitle;
    private String movieDescription;

    public Movie() {

    }

    public Movie(int idMovie, String movieTitle, String movieDescription) {
        this.idMovie = idMovie;
        this.movieTitle = movieTitle;
        this.movieDescription = movieDescription;
    }

    public int getIdMovie() {
        return this.idMovie;
    }

    public void setIdMovie(int idMovie) {
        this.idMovie = idMovie;
    }

    public String getMovieTitle() {
        return this.movieTitle;
    }

    public void setMovieTitle(String movieTitle) {
        this.movieTitle = movieTitle;
    }

    public String getMovieDescription() {
        return this.movieDescription;
    }

    public void setMovieDescription(String movieDescription) {
        this.movieDescription = movieDescription;
    }

}
