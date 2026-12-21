package at.htl.kaindorf.exa_400_cinema.dto;

import at.htl.kaindorf.exa_400_cinema.entity.Genre;
import jakarta.validation.constraints.*;
import lombok.Builder;

@Builder
public record CreateMovieDto(
        @NotNull
        @Min(1888)
        Integer releaseYear,

        @NotNull
        @Positive
        Integer duration,

        @NotNull
        @Min(0)
        @Max(18)
        Integer ageRating,

        @NotBlank
        String title,

        @NotNull
        Genre genre
) {
}
