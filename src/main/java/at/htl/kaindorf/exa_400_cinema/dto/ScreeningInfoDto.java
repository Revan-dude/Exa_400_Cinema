package at.htl.kaindorf.exa_400_cinema.dto;

import com.fasterxml.jackson.annotation.JsonFormat;

import java.time.LocalDate;
import java.time.LocalTime;

public record ScreeningInfoDto(
        long id,
        String movieTitle,
        int availableSeats,
        double occupancy,
        double revenue,

        @JsonFormat(pattern = "dd.MM.yyyy")
        LocalDate date,

        @JsonFormat(pattern = "HH:mm")
        LocalTime time
) {
}
