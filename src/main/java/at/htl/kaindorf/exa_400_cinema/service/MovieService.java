package at.htl.kaindorf.exa_400_cinema.service;

import at.htl.kaindorf.exa_400_cinema.dto.CreateMovieDto;
import at.htl.kaindorf.exa_400_cinema.dto.MovieDto;
import at.htl.kaindorf.exa_400_cinema.entity.Genre;
import at.htl.kaindorf.exa_400_cinema.entity.Movie;
import at.htl.kaindorf.exa_400_cinema.exception.MovieCreationException;
import at.htl.kaindorf.exa_400_cinema.exception.MovieDeletionException;
import at.htl.kaindorf.exa_400_cinema.exception.MovieNotFoundException;
import at.htl.kaindorf.exa_400_cinema.mapper.CreateMovieMapper;
import at.htl.kaindorf.exa_400_cinema.mapper.CustomMovieMapper;
import at.htl.kaindorf.exa_400_cinema.repository.MovieRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;
import java.util.Objects;

@Service
@RequiredArgsConstructor
@Slf4j

public class MovieService {

    private final MovieRepository movieRepository;
    private final CreateMovieMapper createMovieMapper;
    private final CustomMovieMapper customMovieMapper;
    private final ScreeningService screeningService;

    public List<MovieDto> getAllMovies() {
        return movieRepository.findAllMovies().stream()
                .map(customMovieMapper::toDto)
                .sorted(Comparator.comparing(MovieDto::title))
                .toList();
    }


    public MovieDto getMovieById(Long movieId) {
        return movieRepository.findMovieById(movieId)
                .map(customMovieMapper::toDto)
                .orElseThrow(() -> new MovieNotFoundException(String.format("The Movie with the id: %d has not been found!", movieId)));
    }

    public List<MovieDto> getMoviesByGenre(Genre genre) {
        return movieRepository.findMoviesByGenre(genre).stream()
                .map(customMovieMapper::toDto)
                .toList();
    }

    public MovieDto getLongestMovie() {
        return movieRepository.findLongestMovie()
                .map(customMovieMapper::toDto)
                .orElseThrow(() -> new MovieNotFoundException("There are no movies!"));
    }

    public List<Genre> getAllDistinctGenres() {
        return getAllMovies().stream()
                .map(MovieDto::genre)
                .distinct().toList();
    }

    public MovieDto addMovie(CreateMovieDto createMovieDto) {
        Long movieId = movieRepository.getNextMovieId();
        Movie movie = createMovieMapper.toEntity(createMovieDto);
        movie.setId(movieId);

        return movieRepository.saveMovie(movie)
                .map(customMovieMapper::toDto)
                .orElseThrow(() -> new MovieCreationException("Movie + " + movie + " could not be created!"));
    }

    public MovieDto editMovie(Long id, CreateMovieDto patch) {
        Movie movieToBeEdited = movieRepository.findMovieById(id)
                .orElseThrow(() -> new MovieNotFoundException(String.format("The Movie with the id: %d has not been found!", id)));

        movieToBeEdited.setAgeRating(patch.ageRating());
        movieToBeEdited.setTitle(patch.title());
        movieToBeEdited.setGenre(patch.genre());
        movieToBeEdited.setDuration(patch.duration());
        movieToBeEdited.setReleaseYear(patch.duration());

        return customMovieMapper.toDto(movieToBeEdited);
    }

    public void deleteMovieById(Long movieId) {
        Movie movie = movieRepository.findMovieById(movieId)
                .orElseThrow(() -> new MovieNotFoundException(String.format("The Movie with the id: %d has not been found!", movieId)));

        if(!screeningService.getAllScreenings().stream()
                .filter(s -> Objects.equals(s.getMovieId(), movie.getId()))
                .toList().isEmpty()) {
            throw new MovieDeletionException("The Movie with the id: " + movie.getId() + " couldn't get deleted!");
        } else {
            movieRepository.deleteMovie(movie);
        }
    }
}
