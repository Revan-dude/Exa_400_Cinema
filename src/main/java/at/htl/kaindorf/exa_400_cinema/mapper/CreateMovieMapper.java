package at.htl.kaindorf.exa_400_cinema.mapper;

import at.htl.kaindorf.exa_400_cinema.dto.CreateMovieDto;
import at.htl.kaindorf.exa_400_cinema.dto.MovieDto;
import at.htl.kaindorf.exa_400_cinema.entity.Movie;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.springframework.stereotype.Component;

@Component
@Mapper(componentModel = "spring")
public interface CreateMovieMapper {

    @Mapping(target = "releaseYear", ignore = true)
    Movie toEntity(CreateMovieDto createMovieDto);
}
