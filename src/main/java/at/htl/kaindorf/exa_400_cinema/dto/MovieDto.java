package at.htl.kaindorf.exa_400_cinema.dto;

import at.htl.kaindorf.exa_400_cinema.entity.Genre;
import lombok.Builder;

@Builder

public record MovieDto(
        long id,
        String title,
        Integer duration,
        Integer ageRating,
        Genre genre
) {
}
