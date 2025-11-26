package com.nokia.movietask.commands;

import com.nokia.movietask.OrderByLength;
import com.nokia.movietask.InputUtils;
import com.nokia.movietask.movie.Movie;
import com.nokia.movietask.movie.MovieService;
import org.springframework.stereotype.Component;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Component
public class ListMoviesCommands {
    private final MovieService movieService;

    public ListMoviesCommands(MovieService movieService) {
        this.movieService = movieService;
    }

    public void execute(List<String> args) {
        Set<String> flags = new HashSet<>(args);

        boolean showStarring = flags.contains("-v");

        OrderByLength order = OrderByLength.NO;
        if (flags.contains("-la")) order = OrderByLength.ASC;
        if (flags.contains("-ld")) order = OrderByLength.DESC;

        String titleRegex = InputUtils.extractQuoted(args, "-t");
        String directorRegex = InputUtils.extractQuoted(args, "-d");
        String actorRegex = InputUtils.extractQuoted(args, "-a");

        List<Movie> movies = showStarring ? movieService.getMoviesWithActors(titleRegex, directorRegex, actorRegex, order) : movieService.getMovies(titleRegex, directorRegex, actorRegex, order);

        for (Movie m : movies) {
            System.out.println(m);
            if (showStarring && !m.getActors().isEmpty()) {
                System.out.println("\tStarring:");
                m.getActors().forEach(a -> System.out.println("\t\t" + a.getName()));
            }
        }
    }
}
