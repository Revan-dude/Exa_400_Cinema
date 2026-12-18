package at.htl.kaindorf.exa_400_cinema.dto;

public record MovieDto(
        long id,
        String title,
        int duration,
        int ageRating
) {
}
