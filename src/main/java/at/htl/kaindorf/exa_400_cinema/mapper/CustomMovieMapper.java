package at.htl.kaindorf.exa_400_cinema.mapper;

import at.htl.kaindorf.exa_400_cinema.dto.MovieDto;
import at.htl.kaindorf.exa_400_cinema.entity.Movie;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Component
@Slf4j
public class CustomMovieMapper {

    public MovieDto toDto(Movie movie) {
        return MovieDto.builder()
                .id(movie.getId())
                .title(movie.getTitle())
                .duration(movie.getDuration())
                .ageRating(movie.getAgeRating())
                .genre(movie.getGenre())
                .build();
    }
}
