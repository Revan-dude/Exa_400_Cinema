package at.htl.kaindorf.exa_400_cinema.service;

import at.htl.kaindorf.exa_400_cinema.dto.CreateScreeningDto;
import at.htl.kaindorf.exa_400_cinema.dto.ScreeningInfoDto;
import at.htl.kaindorf.exa_400_cinema.entity.Screening;
import at.htl.kaindorf.exa_400_cinema.exception.MovieNotFoundException;
import at.htl.kaindorf.exa_400_cinema.exception.NoScreeningCapacityException;
import at.htl.kaindorf.exa_400_cinema.exception.ScreeningCreationException;
import at.htl.kaindorf.exa_400_cinema.exception.ScreeningNotFoundException;
import at.htl.kaindorf.exa_400_cinema.mapper.CreateScreeningMapper;
import at.htl.kaindorf.exa_400_cinema.repository.MovieRepository;
import at.htl.kaindorf.exa_400_cinema.repository.ScreeningRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Service
@RequiredArgsConstructor
@Slf4j

public class ScreeningService {
    private final ScreeningRepository screeningRepository;
    private final CreateScreeningMapper createScreeningMapper;
    private final MovieRepository movieRepository;

    public List<Screening> getAllScreenings() {
        return screeningRepository.findAllScreenings();
    }


    public Screening getScreeningById(Long id) {
        return screeningRepository.findAllScreenings().stream()
                .filter(s -> Objects.equals(s.getId(), id))
                .findFirst()
                .orElseThrow(() -> new ScreeningNotFoundException("Screening with the id: " + id + " not found!"));
    }

    public List<Screening> getAllScreeningsFromMovie(Long movieId) {
        return screeningRepository.findAllScreenings().stream()
                .filter(s -> Objects.equals(s.getMovieId(), movieId))
                .toList();
    }

    public List<Screening> getAllAvailableScreenings() {
        return screeningRepository.findAllScreenings().stream()
                .filter(s -> s.getSoldTickets() != s.getCapacity())
                .toList();
    }

    public Double getTotalRevenueFromScreenings() {
        return screeningRepository.findAllScreenings().stream()
                .mapToDouble(s -> s.getTicketPrice() * s.getSoldTickets())
                .sum();
    }

    public Double getTotalRevenueFromScreeningsInTimeframe(LocalDate fromDate, LocalDate toDate) {
        return screeningRepository.findAllScreenings().stream()
                .filter(s -> s.getDate().toEpochDay() < toDate.toEpochDay() && s.getDate().toEpochDay() > fromDate.toEpochDay())
                .mapToDouble(s -> s.getTicketPrice() * s.getSoldTickets())
                .sum();
    }

    public Screening addMovie(CreateScreeningDto createScreeningDto) {
        return screeningRepository.saveScreening(createScreeningDto);
    }

    public Screening bookNumberOfTicketsForScreening(Long screeningId, Integer amount) {
        Screening screening = getScreeningById(screeningId);

        if ((screening.getCapacity() - screening.getSoldTickets()) - amount < 0) {
            throw new NoScreeningCapacityException("There are only " + (screening.getCapacity() - screening.getSoldTickets()) + " tickets left!");
        }

        screening.setSoldTickets(screening.getSoldTickets() + amount);

        return screening;
    }
}
