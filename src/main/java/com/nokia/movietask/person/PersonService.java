package com.nokia.movietask.person;

import com.nokia.movietask.movie.Movie;
import com.nokia.movietask.movie.MovieRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PersonService {
    private final PersonRepository personRepository;
    private final MovieRepository movieRepository;

    public PersonService(PersonRepository personRepository, MovieRepository movieRepository) {
        this.personRepository = personRepository;
        this.movieRepository = movieRepository;
    }

    public Optional<Person> getByName(String name) {
        return personRepository.findById(name);
    }

    public void add(Person person) {
        personRepository.save(person);
    }

    public void delete(Person person) {
        personRepository.delete(person);
    }

    public boolean isDirector(Person person) {
        return movieRepository.countDirectedMovies(person.getName()) > 0;
    }

    @Transactional
    public void removePersonFromAllMovies(Person actorToRemove) {
        List<Movie> movies = movieRepository.findActorMovies(actorToRemove.getName());

        for (Movie movie : movies) {
            // Reload movie with ALL actors
            Movie fullMovie = movieRepository.findMovieWithActors(movie.getTitle(), movie.getDirector().getName());
            fullMovie.getActors().removeIf(movieActor -> movieActor.getName().equals(actorToRemove.getName()));
            movieRepository.save(fullMovie);
        }
    }
}
