package at.htl.kaindorf.exa_400_cinema.dto;

import at.htl.kaindorf.exa_400_cinema.entity.Genre;
import lombok.Builder;

@Builder
public record CreateMovieDto(
        int releaseYear,
        int duration,
        int ageRating,
        String title,
        Genre genre
) {
}
