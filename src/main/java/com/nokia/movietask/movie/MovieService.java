package com.nokia.movietask.movie;

import com.nokia.movietask.OrderByLength;
import com.nokia.movietask.person.Person;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

@Service
public class MovieService {
    private final MovieRepository movieRepository;

    public MovieService(MovieRepository movieRepository) {
        this.movieRepository = movieRepository;
    }

    private static List<Movie> filterAndSort(String titleRegex, String directorRegex, String actorRegex, OrderByLength orderByLength, List<Movie> movies) {
        if (titleRegex != null) {
            Pattern pattern = Pattern.compile(titleRegex);
            movies = movies.stream().filter(m -> pattern.matcher(m.getTitle()).matches()).collect(Collectors.toList());
        }

        if (directorRegex != null) {
            Pattern pattern = Pattern.compile(directorRegex);
            movies = movies.stream().filter(m -> pattern.matcher(m.getDirector().getName()).matches()).collect(Collectors.toList());
        }

        if (actorRegex != null) {
            Pattern pattern = Pattern.compile(actorRegex);
            movies = movies.stream().filter(m -> m.getActors().stream().anyMatch(a -> pattern.matcher(a.getName()).matches())).collect(Collectors.toList());
        }

        switch (orderByLength) {
            case ASC -> movies.sort(Comparator.comparingInt(Movie::getLength));
            case DESC -> movies.sort(Comparator.comparingInt(Movie::getLength).reversed());
        }
        return movies;
    }

    public List<Movie> getAllMovies() {
        return movieRepository.findAll();
    }

    public List<Movie> getAllMoviesWithActors() {
        return movieRepository.findAllWithActors();
    }

    public void add(Movie movie) {
        movieRepository.save(movie);
    }

//    @Transactional
//    public void removeActor(Movie movie, Person actor) {
//        movie.getActors().size(); // Initialize lazy collection
//        movie.getActors().remove(actor);
//        movieRepository.save(movie);
//    }

    public List<Movie> getMovies(String titleRegex, String directorRegex, String actorRegex, OrderByLength orderByLength) {
        List<Movie> movies = getAllMovies();

        movies = filterAndSort(titleRegex, directorRegex, actorRegex, orderByLength, movies);

        return movies;
    }

    public List<Movie> getMoviesWithActors(String titleRegex, String directorRegex, String actorRegex, OrderByLength orderByLength) {
        List<Movie> movies = getAllMoviesWithActors();

        movies = filterAndSort(titleRegex, directorRegex, actorRegex, orderByLength, movies);

        return movies;
    }
}
