package at.htl.kaindorf.exa_400_cinema.entity;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@EqualsAndHashCode(onlyExplicitlyIncluded = true)

public class Screening {

    private long id;

    @EqualsAndHashCode.Include
    private long movieId;

    @EqualsAndHashCode.Include
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate date;

    @EqualsAndHashCode.Include
    @JsonFormat(pattern = "HH:mm:ss")
    private LocalTime time;

    private Integer capacity;

    private Integer soldTickets;

    private double ticketPrice;
}
