package org.lessons.java.best.of.the.year.controller;

import java.util.ArrayList;

import org.lessons.java.best.of.the.year.classes.Movie;
import org.lessons.java.best.of.the.year.classes.Song;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/")
public class PageController {

    @GetMapping("/")
    public String index(String name, Model model) {
        model.addAttribute("name", "Davide");
        return "index";
    }

    private ArrayList<Movie> getBestMovies() {
        ArrayList<Movie> movies = new ArrayList<>();

        movies.add(new Movie(1, "Una poltrona per due"));
        movies.add(new Movie(2, "Il gladiatore"));
        movies.add(new Movie(3, "Il signore degli anelli"));

        return movies;
    }

    private ArrayList<Song> getBestSongs() {
        ArrayList<Song> songs = new ArrayList<>();

        songs.add(new Song(1, "Don't stop me now"));
        songs.add(new Song(2, "One"));
        songs.add(new Song(3, "Un senso"));

        return songs;
    }

    @GetMapping("/movies")
    public String movies(Model model) {

        String movieTitle = "";
        int i = 0;

        for (Movie movie : getBestMovies()) {

            if (i > 0) {
                movieTitle += ", ";
            }

            movieTitle += movie.getMovieTitle();
            i++;
        }

        model.addAttribute("movies", movieTitle);

        return "movies/index";
    }

    @GetMapping("/movies/{id}")
    public String movie(@PathVariable int id, Model model) {

        for (Movie movie : getBestMovies()) {

            if (movie.getIdMovie() == id) {
                model.addAttribute("movie", movie.getMovieTitle());
                break;
            }
        }

        return "movies/show";
    }

    @GetMapping("/songs")
    public String songs(Model model) {

        String songTitle = "";
        int i = 0;

        for (Song song : getBestSongs()) {

            if (i > 0) {
                songTitle += ", ";
            }

            songTitle += song.getSongTitle();
            i++;
        }

        model.addAttribute("songs", songTitle);

        return "songs/index";
    }

    @GetMapping("/songs/{id}")
    public String song(@PathVariable int id, Model model) {

        for (Song song : getBestSongs()) {

            if (song.getIdSong() == id) {
                model.addAttribute("song", song.getSongTitle());
                break;
            }
        }

        return "songs/show";
    }

}
