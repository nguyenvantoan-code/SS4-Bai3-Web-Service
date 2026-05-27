package com.re.hackathong.ss4.controller;

import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/v1")
public class MovieController {

    static class Movie {

        private String movieId;
        private String title;
        private String genre;
        private double rating;

        public Movie() {
        }

        public Movie(String movieId, String title,
                     String genre, double rating) {

            this.movieId = movieId;
            this.title = title;
            this.genre = genre;
            this.rating = rating;
        }

        public String getMovieId() {
            return movieId;
        }

        public void setMovieId(String movieId) {
            this.movieId = movieId;
        }

        public String getTitle() {
            return title;
        }

        public void setTitle(String title) {
            this.title = title;
        }

        public String getGenre() {
            return genre;
        }

        public void setGenre(String genre) {
            this.genre = genre;
        }

        public double getRating() {
            return rating;
        }

        public void setRating(double rating) {
            this.rating = rating;
        }
    }

    // Danh sách mẫu
    private List<Movie> movies = new ArrayList<>();

    public MovieController() {

        movies.add(new Movie("M001",
                "Inception",
                "Sci-Fi",
                8.8));

        movies.add(new Movie("M002",
                "Parasite",
                "Drama",
                8.6));

        movies.add(new Movie("M003",
                "Interstellar",
                "Sci-Fi",
                8.7));
    }

    // =========================
    // A. Lấy phim theo ID
    // =========================
    @GetMapping("/movies/{movieId}")
    public Movie getMovieById(
            @PathVariable String movieId) {

        for (Movie movie : movies) {
            if (movie.getMovieId().equals(movieId)) {
                return movie;
            }
        }

        return null;
    }

    // =========================
    // B. Lọc theo genre
    // =========================
    @GetMapping("/movies")
    public List<Movie> getMoviesByGenre(
            @RequestParam String genre) {

        List<Movie> result = new ArrayList<>();

        for (Movie movie : movies) {
            if (movie.getGenre()
                    .equalsIgnoreCase(genre)) {

                result.add(movie);
            }
        }

        return result;
    }
}