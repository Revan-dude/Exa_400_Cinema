package at.htl.kaindorf.exa_400_cinema.controller;

import at.htl.kaindorf.exa_400_cinema.dto.CreateMovieDto;
import at.htl.kaindorf.exa_400_cinema.dto.CreateScreeningDto;
import at.htl.kaindorf.exa_400_cinema.dto.MovieDto;
import at.htl.kaindorf.exa_400_cinema.entity.Screening;
import at.htl.kaindorf.exa_400_cinema.service.ScreeningService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import javax.swing.plaf.SpinnerUI;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

@RestController
@RequestMapping(value = "/screenings")
@CrossOrigin(origins = "*")
@Slf4j
@RequiredArgsConstructor

public class ScreeningController {
    private final ScreeningService screeningService;
    @GetMapping("/all")
    public ResponseEntity<List<Screening>> getAllScreenings() {
        log.info("GET: allScreenings");

        List<Screening> screenings = screeningService.getAllScreenings();

        return ResponseEntity.ok(screenings);
    }

    @GetMapping("{id}")
    public ResponseEntity<Screening> getScreeningById(@PathVariable Long id) {
        log.info("GET: screeningById");

        return ResponseEntity.ok(
                screeningService.getScreeningById(id)
        );
    }

    @GetMapping
    public ResponseEntity<List<Screening>> getAllScreeningsFromMovie(@RequestParam("movieId") Long movieId
    ) {
        log.info("GET: allScreeningsFromMovie");

        return ResponseEntity.ok(
                screeningService.getAllScreeningsFromMovie(movieId)
        );
    }

    @GetMapping("/available")
    public ResponseEntity<List<Screening>> getAllAvailableScreenings() {
        log.info("GET: allAvailableScreenings");

        return ResponseEntity.ok(
                screeningService.getAllAvailableScreenings()
        );
    }

    @GetMapping("/revenue/total")
    public ResponseEntity<Double> getTotalRevenueFromScreenings() {
        log.info("GET: totalRevenueFromScreenings");

        return ResponseEntity.ok(
                screeningService.getTotalRevenueFromScreenings()
        );
    }

    @GetMapping("/revenue")
    public ResponseEntity<Double> getTotalRevenueFromScreeningsInTimeframe(
            @RequestParam("from") String from,
            @RequestParam("to") String to
    ) {
        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd.MM.yyyy");

        LocalDate fromDate = LocalDate.parse(from, dtf);
        LocalDate toDate = LocalDate.parse(to, dtf);

        return ResponseEntity.ok(
                screeningService.getTotalRevenueFromScreeningsInTimeframe(fromDate, toDate)
        );
    }

    @PostMapping
    public ResponseEntity<Screening> addScreening(
            @RequestBody CreateScreeningDto createScreeningDto
    ) {
        log.info("POST: screening");

        Screening screening = screeningService.addMovie(createScreeningDto);

        return ResponseEntity.created(
                ServletUriComponentsBuilder
                        .fromCurrentRequest()
                        .path("/{id}")
                        .buildAndExpand(screening.getId())
                        .toUri()
        ).body(screening);
    }

    @PatchMapping("/{id}/book")
    public ResponseEntity<Screening> bookNumberOfTicketsForScreening(
            @PathVariable("id") Long screeningId,
            @RequestParam("amount") Integer amount
    ) {
        log.info("PATCH: bookNumberOfTicketsForScreening");

        return ResponseEntity.ok(
                screeningService.bookNumberOfTicketsForScreening(screeningId, amount)
        );
    }
}
