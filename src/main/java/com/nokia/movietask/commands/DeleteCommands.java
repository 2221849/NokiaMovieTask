package com.nokia.movietask.commands;

import com.nokia.movietask.InputUtils;
import com.nokia.movietask.movie.MovieService;
import com.nokia.movietask.person.Person;
import com.nokia.movietask.person.PersonService;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class DeleteCommands {
    private final PersonService personService;

    public DeleteCommands(PersonService personService) {
        this.personService = personService;
    }

    public void execute(List<String> args) {
        String name = InputUtils.extractQuoted(args, "-p");
        try {
            Person person = personService.getByName(name).orElseThrow(() -> new EntityNotFoundException("- We could not find \"" + name + "\", try again!"));

            if (personService.isDirector(person)) {
                throw new IllegalArgumentException("- " + name + " can't be deleted, directors can't be deleted");
            }

            personService.removePersonFromAllMovies(person);
            personService.delete(person);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}