package at.htl.kaindorf.exa_400_cinema.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Builder;

import java.time.LocalDate;
import java.time.LocalTime;

@Builder

public record ScreeningInfoDto(
        long id,
        String movieTitle,
        Integer availableSeats,
        double occupancy,
        double revenue,

        @JsonFormat(pattern = "dd.MM.yyyy")
        LocalDate date,

        @JsonFormat(pattern = "HH:mm")
        LocalTime time
) {
}
