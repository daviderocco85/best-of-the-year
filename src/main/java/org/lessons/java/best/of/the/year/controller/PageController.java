package org.lessons.java.best.of.the.year.controller;

import java.util.ArrayList;

import org.lessons.java.best.of.the.year.classes.Movie;
import org.lessons.java.best.of.the.year.classes.Song;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.server.ResponseStatusException;

@Controller
@RequestMapping("/")
public class PageController {

    @GetMapping("/")
    public String home(String name, Model model) {
        model.addAttribute("name", "Davide");
        return "home";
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

        model.addAttribute("movies", getBestMovies());

        return "movies/index";
    }

    /*
     * @GetMapping("/movies/{id}")
     * public String movie(@PathVariable int id, Model model) {
     * 
     * for (Movie movie : getBestMovies()) {
     * 
     * if (movie.getIdMovie() == id) {
     * model.addAttribute("movie", movie);
     * break;
     * }
     * }
     * 
     * return "movies/show";
     * }
     */
    @GetMapping("/movies/{id}")
    public String movie(@PathVariable int id, Model model) {

        for (Movie movie : getBestMovies()) {

            if (movie.getIdMovie() == id) {
                model.addAttribute("movie", movie);
                return "movies/show";
            }
        }

        throw new ResponseStatusException(HttpStatus.NOT_FOUND);
    }

    @GetMapping("/songs")
    public String songs(Model model) {

        model.addAttribute("songs", getBestSongs());

        return "songs/index";
    }

    /*
     * @GetMapping("/songs/{id}")
     * public String song(@PathVariable int id, Model model) {
     * 
     * for (Song song : getBestSongs()) {
     * 
     * if (song.getIdSong() == id) {
     * model.addAttribute("song", song);
     * break;
     * }
     * }
     * 
     * return "songs/show";
     * }
     */

    @GetMapping("/songs/{id}")
    public String song(@PathVariable int id, Model model) {

        for (Song song : getBestSongs()) {

            if (song.getIdSong() == id) {
                model.addAttribute("song", song);
                return "songs/show";
            }
        }

        throw new ResponseStatusException(HttpStatus.NOT_FOUND);
    }

}
