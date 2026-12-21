package at.htl.kaindorf.exa_400_cinema.repository;

import at.htl.kaindorf.exa_400_cinema.entity.Genre;
import at.htl.kaindorf.exa_400_cinema.entity.Movie;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import tools.jackson.databind.ObjectMapper;

import java.io.InputStream;
import java.util.*;

@Component
@Slf4j
@RequiredArgsConstructor

public class MovieRepository {

    private final ObjectMapper objectMapper;
    private List<Movie> movieList;
    private final ObjectMapper mapper;

    @PostConstruct
    public void initDatabase() {
        log.info("Init of Movie Database started!");
        log.info("loading json file...");

        movieList = new ArrayList<>();

        try (InputStream jsonStream = this.getClass().getResourceAsStream("/movies.json")) {

            movieList = objectMapper.readerForListOf(Movie.class)
                    .readValue(jsonStream);

            log.info("Init was successful!");
            log.info("{} movies", movieList.size());
        } catch (Exception e) {
            log.error("Failed on init!!!");
            log.error(e.getMessage());
        }
    }

    public List<Movie> findAllMovies() {
        return movieList;
    }

    public Optional<Movie> findMovieById(Long movieId) {
        return movieList.stream()
                .filter(m -> Objects.equals(m.getId(), movieId))
                .findFirst();
    }

    public List<Movie> findMoviesByGenre(Genre genre) {
        return movieList.stream()
                .filter(m -> Objects.equals(m.getGenre(), genre))
                .toList();
    }

    public Optional<Movie> findLongestMovie() {
        return movieList.stream()
                .max(Comparator.comparing(Movie::getDuration));
    }

    public Long getNextMovieId() {
        return movieList.stream().mapToLong(Movie::getId).max().orElse(0) + 1;
    }

    public Optional<Movie> saveMovie(Movie movie) {
        if(!movieList.contains(movie)) {
            movieList.add(movie);

            return Optional.of(movie);
        }

        return Optional.empty();
    }

    public void deleteMovie(Movie movie) {
        movieList.remove(movie);
    }
}
