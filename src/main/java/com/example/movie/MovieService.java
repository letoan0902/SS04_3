package com.example.movie;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class MovieService {

    private final List<Movie> movies = new ArrayList<>();

    public MovieService() {
        // Dữ liệu mẫu
        movies.add(new Movie("M001", "Interstellar", "Sci-Fi", 2014, "Christopher Nolan", 8.6));
        movies.add(new Movie("M002", "The Matrix", "Sci-Fi", 1999, "Wachowski Sisters", 8.7));
        movies.add(new Movie("M003", "Inception", "Sci-Fi", 2010, "Christopher Nolan", 8.8));
        movies.add(new Movie("M004", "The Godfather", "Crime", 1972, "Francis Ford Coppola", 9.2));
        movies.add(new Movie("M005", "Parasite", "Thriller", 2019, "Bong Joon-ho", 8.5));
    }

    /**
     * Tìm phim theo ID (dùng cho @PathVariable)
     */
    public Movie findById(String movieId) {
        return movies.stream()
                .filter(m -> m.getMovieId().equals(movieId))
                .findFirst()
                .orElse(null);
    }

    /**
     * Lọc phim theo thể loại (dùng cho @RequestParam)
     */
    public List<Movie> findByGenre(String genre) {
        return movies.stream()
                .filter(m -> m.getGenre().equalsIgnoreCase(genre))
                .collect(Collectors.toList());
    }
}
