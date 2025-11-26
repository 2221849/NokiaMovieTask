package com.nokia.movietask.movie;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MovieRepository extends JpaRepository<Movie, MovieId> {
    @Query("SELECT DISTINCT m FROM Movie m LEFT JOIN FETCH m.actors")
    List<Movie> findAllWithActors();

    @Query("SELECT DISTINCT m FROM Movie m JOIN m.actors a WHERE a.name = :name")
    List<Movie> findActorMovies(@Param("name") String name);

    @Query("SELECT m FROM Movie m JOIN FETCH m.actors WHERE m.title = :title AND m.director.name = :directorName")
    Movie findMovieWithActors(@Param("title") String title, @Param("directorName") String directorName);

    @Query("SELECT COUNT(m) FROM Movie m WHERE m.director.name = :name")
    int countDirectedMovies(@Param("name") String name);
}
