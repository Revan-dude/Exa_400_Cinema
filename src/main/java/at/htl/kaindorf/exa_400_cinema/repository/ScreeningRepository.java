package at.htl.kaindorf.exa_400_cinema.repository;

import at.htl.kaindorf.exa_400_cinema.dto.CreateScreeningDto;
import at.htl.kaindorf.exa_400_cinema.entity.Screening;
import at.htl.kaindorf.exa_400_cinema.exception.MovieNotFoundException;
import at.htl.kaindorf.exa_400_cinema.exception.ScreeningCreationException;
import at.htl.kaindorf.exa_400_cinema.mapper.CreateScreeningMapper;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import tools.jackson.databind.ObjectMapper;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

@Component
@Slf4j
@RequiredArgsConstructor

public class ScreeningRepository {

    private List<Screening> screeningList;
    private final ObjectMapper objectMapper;
    private final CreateScreeningMapper createScreeningMapper;
    private final MovieRepository movieRepository;

    @PostConstruct

    public void initDatabase() {
        log.info("Init of Screening Database started!");
        log.info("loading json file...");

        screeningList = new ArrayList<>();

        try (InputStream jsonStream = this.getClass().getResourceAsStream("/screenings.json")) {

            screeningList = objectMapper.readerForListOf(Screening.class)
                    .readValue(jsonStream);

            log.info("Init was successful!");
            log.info("{} screenings", screeningList.size());
        } catch (Exception e) {
            log.error("Failed on init!!!");
            log.error(e.getMessage());
        }
    }

    public List<Screening> findAllScreenings() {
        return screeningList;
    }

    public Long getNextScreeningId() {
        return screeningList.stream().mapToLong(Screening::getId).max().orElse(0) + 1;
    }

    public Screening saveScreening(CreateScreeningDto createScreeningDto) {
        Long screeningId = getNextScreeningId();
        Screening screening = createScreeningMapper.toEntity(createScreeningDto);
        screening.setId(screeningId);
        screening.setSoldTickets(0);

        if (findAllScreenings().contains(screening)) {
            throw new ScreeningCreationException("Screening couldn't get created!");
        } else if (movieRepository.findMovieById(screening.getMovieId()).isEmpty()){
            throw new MovieNotFoundException("Movie with the id: " + screening.getMovieId() + " couldn't be found!");
        } else {
            screeningList.add(screening);
            return screening;
        }
    }
}
