package com.nokia.movietask.commands;

import com.nokia.movietask.InputUtils;
import com.nokia.movietask.movie.Movie;
import com.nokia.movietask.movie.MovieService;
import com.nokia.movietask.person.Person;
import com.nokia.movietask.person.PersonService;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;

@Component
public class AddCommands {
    private final MovieService movieService;
    private final PersonService personService;

    public AddCommands(MovieService movieService, PersonService personService) {
        this.movieService = movieService;
        this.personService = personService;
    }

    public void execute(List<String> args, Scanner scanner) {
        switch (args.get(0)) {
            case "-p" -> addPerson(scanner);
            case "-m" -> addMovie(scanner);
        }
    }

    private void addPerson(Scanner scanner) {
        String name;
        while (true) {
            System.out.print("Name: ");
            name = scanner.nextLine().trim();
            if (personService.getByName(name).isEmpty()) break;
            System.out.println("- Person with this name already exists!");
        }

        System.out.print("Nationality: ");
        String nationality = scanner.nextLine().trim();

        personService.add(new Person(name, nationality));
    }

    private void addMovie(Scanner scanner) {
        System.out.print("Title: ");
        String title = scanner.nextLine().trim();

        int lengthSeconds;
        while (true) {
            System.out.print("Length (hh:mm:ss): ");
            String lengthStr = scanner.nextLine().trim();
            try {
                lengthSeconds = InputUtils.parseLengthToSeconds(lengthStr);
                break;
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }

        Person director;
        System.out.print("Director: ");
        String name = scanner.nextLine().trim();
        while (true) {
            try {
                director = readPerson(name);
                break;
            } catch (EntityNotFoundException e) {
                System.out.println(e.getMessage());
            }
        }

        List<Person> actors = new ArrayList<>();
        System.out.print("Starring: ");
        while (true) {
            String actorName = scanner.nextLine().trim();
            if (actorName.equalsIgnoreCase("exit")) break;
            try {
                actors.add(readPerson(actorName));
            } catch (EntityNotFoundException e) {
                System.out.println(e.getMessage());
            }
        }

        Movie movie = new Movie(title, director, lengthSeconds);
        movie.setActors(actors);
        movieService.add(movie);
    }

    private Person readPerson(String name) {
        Optional<Person> person = personService.getByName(name);
        if (person.isPresent()) return person.get();
        throw new EntityNotFoundException("- We could not find \"" + name + "\", try again!");
    }
}
