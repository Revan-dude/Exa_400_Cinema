package at.htl.kaindorf.exa_400_cinema.entity;

import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@EqualsAndHashCode(onlyExplicitlyIncluded = true)

public class Movie {

    private long id;

    @EqualsAndHashCode.Include
    private String title;

    private int duration;

    @EqualsAndHashCode.Include
    private int releaseYear;

    private int ageRating;

    private Genre genre;
}
