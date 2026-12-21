package at.htl.kaindorf.exa_400_cinema.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Builder;

import java.time.LocalDate;
import java.time.LocalTime;

@Builder

public record CreateScreeningDto(
    long movieId,
    Integer capacity,
    double ticketPrice,

    @JsonFormat(pattern = "dd.MM.yyyy")
    LocalDate date,

    @JsonFormat(pattern = "HH:mm")
    LocalTime time
) {
}
