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
    public String home(Model model) {
        model.addAttribute("name", "Davide");
        return "home";
    }

    private ArrayList<Movie> getBestMovies() {
        ArrayList<Movie> movies = new ArrayList<>();

        movies.add(new Movie(1, "Una poltrona per due",
                "E' un film del 1983 diretto da John Landis e interpretato da Dan Aykroyd, Eddie Murphy e Jamie Lee Curtis."));
        movies.add(new Movie(2, "Il gladiatore",
                "E' un film del 2000, vincitore di molti premi oscar, diretto da Ridley Scott e interpretato da Russell Crowe, Joaquin Phoenix, Connie Nielsen, Oliver Reed, Derek Jacobi, Djimon Hounsou e Richard Harris."));
        movies.add(new Movie(3, "Il signore degli anelli - La compagnia dell'anello",
                "E' un film del 2001, vincitore di 4 premi oscar, diretto da Peter Jackson e interpretato da Elijah Wood, Ian McKellen, Liv Tyler, Viggo Mortensen, Sean Astin, Cate Blanchett."));

        return movies;
    }

    private ArrayList<Song> getBestSongs() {
        ArrayList<Song> songs = new ArrayList<>();

        songs.add(new Song(1, "Don't stop me now",
                "E' un singolo del gruppo musicale rock britannico Queen, scritto e composto da Freddie Mercury, pubblicato nel gennaio 1979"));
        songs.add(new Song(2, "One",
                "E' un singolo del gruppo musicale rock irlandese U2 scritto e composta da Bono Vox, pubblicato nel marzo 1992"));
        songs.add(new Song(3, "Un senso",
                "E' un singolo scritto e composto da Saverio Grandi, Gaetano Curreri e cantato da Vasco Rossi, pubblicato nell'aprile 2004"));

        return songs;
    }

    @GetMapping("/movies")
    public String movies(Model model) {

        model.addAttribute("movies", getBestMovies());

        return "movies/index";
    }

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
