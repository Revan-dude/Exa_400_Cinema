package at.htl.kaindorf.exa_400_cinema.mapper;

import at.htl.kaindorf.exa_400_cinema.dto.CreateMovieDto;
import at.htl.kaindorf.exa_400_cinema.dto.CreateScreeningDto;
import at.htl.kaindorf.exa_400_cinema.entity.Movie;
import at.htl.kaindorf.exa_400_cinema.entity.Screening;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.springframework.stereotype.Component;

@Component
@Mapper(componentModel = "spring")
public interface CreateScreeningMapper {
    Screening toEntity(CreateScreeningDto createScreeningDto);
}
