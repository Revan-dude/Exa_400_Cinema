package at.htl.kaindorf.exa_400_cinema.controller;

import at.htl.kaindorf.exa_400_cinema.dto.CreateMovieDto;
import at.htl.kaindorf.exa_400_cinema.dto.MovieDto;
import at.htl.kaindorf.exa_400_cinema.entity.Genre;
import at.htl.kaindorf.exa_400_cinema.service.MovieService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.util.List;

@RestController
@RequestMapping(value = "/movies")
@CrossOrigin(origins = "*")
@Slf4j
@RequiredArgsConstructor

public class MovieController {
    private final MovieService movieService;
    @GetMapping("/all")
    public ResponseEntity<List<MovieDto>> getAllMovies() {
        log.info("GET: getAllMovies");

        List<MovieDto> movies = movieService.getAllMovies();

        return ResponseEntity.ok(movies);
    }

    @GetMapping("/{id}")
    public ResponseEntity<MovieDto> getMovieById(
            @PathVariable("id") Long movieId
    ) {
        log.info("GET: movieById");

        return ResponseEntity.ok(
                movieService.getMovieById(movieId)
        );
    }

    @GetMapping
    public ResponseEntity<List<MovieDto>> getMoviesByGenre(
            @RequestParam("genre") Genre genre
    ) {
        log.info("GET: moviesByGenre");

        return ResponseEntity.ok(
                movieService.getMoviesByGenre(genre)
        );
    }

    @GetMapping("/longest")

    public ResponseEntity<MovieDto> getLongestMovie() {
        log.info("GET: longestMovie");

        return ResponseEntity.ok(
                movieService.getLongestMovie()
        );
    }

    @GetMapping("/genres")

    public ResponseEntity<List<Genre>> getAllDistinctGenres() {
        log.info("GET: allDistinctGenres");

        return ResponseEntity.ok(
                movieService.getAllDistinctGenres()
        );
    }

    @PostMapping
    public ResponseEntity<MovieDto> addMovie(
            @RequestBody CreateMovieDto createMovieDto
    ) {
        log.info("POST: movie");

        MovieDto movie = movieService.addMovie(createMovieDto);

        return ResponseEntity.created(
                ServletUriComponentsBuilder
                        .fromCurrentRequest()
                        .path("/{id}")
                        .buildAndExpand(movie.id())
                        .toUri()
        ).body(movie);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<MovieDto> editMovie(@PathVariable("id") Long movieId, @RequestBody CreateMovieDto patch) {
        log.info("PATCH: movie");

        return ResponseEntity.ok(
                movieService.editMovie(movieId, patch)
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity deleteMovie(@PathVariable("id") Long movieId) {
        log.info("DELETE: movie");

        movieService.deleteMovieById(movieId);
        return ResponseEntity.status(HttpStatus.valueOf(204)).build();

    }
}
