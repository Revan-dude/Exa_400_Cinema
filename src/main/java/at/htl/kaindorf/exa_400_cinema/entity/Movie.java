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

    private Integer duration;

    @EqualsAndHashCode.Include
    private Integer releaseYear;

    private Integer ageRating;

    private Genre genre;
}
