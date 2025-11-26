package com.nokia.movietask.movie;

import java.io.Serializable;
import java.util.Objects;

@SuppressWarnings("unused")
public class MovieId implements Serializable {
    private String title;
    private String director;

    public MovieId() {
    }

    public MovieId(String title, String director) {
        this.title = title;
        this.director = director;
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof MovieId movieId)) return false;
        return Objects.equals(title, movieId.title) && Objects.equals(director, movieId.director);
    }

    @Override
    public int hashCode() {
        return Objects.hash(title, director);
    }
}
