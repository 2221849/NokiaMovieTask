package com.nokia.movietask.movie;

import com.nokia.movietask.person.Person;
import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Entity
@IdClass(MovieId.class)
@SuppressWarnings("unused")
public class Movie {
    @Id
    private String title;

    @Id
    @ManyToOne
    @JoinColumn(name = "director_name")
    private Person director;

    private int length;

    @ManyToMany
    @JoinTable(
            name = "MOVIE_ACTORS",
            joinColumns = @JoinColumn(name = "movie_title", referencedColumnName = "title"),
            inverseJoinColumns = @JoinColumn(name = "actor_name", referencedColumnName = "name")
    )
    private List<Person> actors;

    public Movie() {

    }

    public Movie(String title, Person director, int length) {
        this.title = title;
        this.director = director;
        this.length = length;
        this.actors = new ArrayList<>();
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public Person getDirector() {
        return director;
    }

    public void setDirector(Person director) {
        this.director = director;
    }

    public int getLength() {
        return length;
    }

    public void setLength(int length) {
        this.length = length;
    }

    public List<Person> getActors() {
        return actors;
    }

    public void setActors(List<Person> actors) {
        this.actors = actors;
    }

    public void addActor(Person actor) {
        this.actors.add(actor);
    }

    public void removeActor(Person actor) {
        this.actors.remove(actor);
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Movie movie)) return false;
        return Objects.equals(title, movie.title) && Objects.equals(director, movie.director);
    }

    @Override
    public int hashCode() {
        return Objects.hash(title, director.hashCode());
    }

    @Override
    public String toString() {
        return title + " by " + director.getName() + ", " + this.getLengthFormatted();
    }

    @Transient
    public String getLengthFormatted() {
        int h = length / 3600;
        int m = (length % 3600) / 60;
        int s = length % 60;
        return String.format("%02d:%02d:%02d", h, m, s);
    }
}
