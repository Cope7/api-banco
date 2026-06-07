package scc.banco.exceptions;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ErrorDetalles> manejarRecursoNoEncontrado(ResourceNotFoundException ex, WebRequest request) {
        ErrorDetalles errorDetalles = new ErrorDetalles(LocalDateTime.now(),ex.getMessage(),
                request.getDescription(false));
        return new ResponseEntity<ErrorDetalles>(errorDetalles, HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorDetalles> manejarErroresDeValidacion(MethodArgumentNotValidException ex, WebRequest request) {
        List<String> errores = ex.getBindingResult().getAllErrors().stream()
                .map(error -> ((FieldError) error).getField() + ": " + error.getDefaultMessage())
                .collect(Collectors.toList());

        ErrorDetalles errorDetalles = new ErrorDetalles(
                LocalDateTime.now(),"Error de validación",
                request.getDescription(false),
                errores);
        return new ResponseEntity<ErrorDetalles>(errorDetalles, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<ErrorDetalles> manejarArgumentoIlegal(IllegalArgumentException ex, WebRequest request) {
        ErrorDetalles errorDetalles = new ErrorDetalles(
                LocalDateTime.now(),
                "Argumento inválido: " + ex.getMessage(),
                request.getDescription(false));
        return new ResponseEntity<ErrorDetalles>(errorDetalles, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorDetalles> manejarErroresGenerales(Exception ex, WebRequest request) {
        ErrorDetalles errorDetalles = new ErrorDetalles(LocalDateTime.now(),"Error interno del servidor",
                request.getDescription(false));
        return new ResponseEntity<ErrorDetalles>(errorDetalles, HttpStatus.INTERNAL_SERVER_ERROR);
    }
}
