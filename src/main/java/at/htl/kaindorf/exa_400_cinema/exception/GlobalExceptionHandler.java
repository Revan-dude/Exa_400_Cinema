package at.htl.kaindorf.exa_400_cinema.exception;

import at.htl.kaindorf.exa_400_cinema.entity.Screening;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(MovieNotFoundException.class)
    public ProblemDetail handleMovieNotFoundException(MovieNotFoundException e) {
        log.warn("MovieNotFoundException {" + e.getMessage() + "}");
        return ProblemDetail.forStatusAndDetail(HttpStatus.NOT_FOUND, e.getMessage());
    }

    @ExceptionHandler(MovieCreationException.class)
    public  ProblemDetail handleMovieCreationException(MovieCreationException e) {
        log.warn("MovieCreationException {" + e.getMessage() + "}");
        return ProblemDetail.forStatusAndDetail(HttpStatus.CONFLICT, e.getMessage());
    }

    @ExceptionHandler(MovieDeletionException.class)
    public  ProblemDetail handleMovieDeletionException(MovieDeletionException e) {
        log.warn("MovieDeletionException {" + e.getMessage() + "}");
        return ProblemDetail.forStatusAndDetail(HttpStatus.CONFLICT, e.getMessage());
    }

    @ExceptionHandler(ScreeningNotFoundException.class)
    public  ProblemDetail handleScreeningNotFoundException(ScreeningNotFoundException e) {
        log.warn("ScreeningNotFoundException {" + e.getMessage() + "}");
        return ProblemDetail.forStatusAndDetail(HttpStatus.NOT_FOUND, e.getMessage());
    }

    @ExceptionHandler(ScreeningCreationException.class)
    public  ProblemDetail handleScreeningCreationException(ScreeningCreationException e) {
        log.warn("ScreeningCreationException {" + e.getMessage() + "}");
        return ProblemDetail.forStatusAndDetail(HttpStatus.CONFLICT, e.getMessage());
    }

    @ExceptionHandler(NoScreeningCapacityException.class)
    public  ProblemDetail handleNoScreeningCapacityException(NoScreeningCapacityException e) {
        log.warn("NoScreeningCapacityException {" + e.getMessage() + "}");
        return ProblemDetail.forStatusAndDetail(HttpStatus.CONFLICT, e.getMessage());
    }
}
