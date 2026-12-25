package ma.formations.multiconnector.presentation.rest;

import ma.formations.multiconnector.dtos.exception.ErrorResponse;
import ma.formations.multiconnector.service.exception.BusinessException;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.validation.ObjectError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

import java.util.ArrayList;
import java.util.List;

@ControllerAdvice
public class ExceptionHandlerController
        extends ResponseEntityExceptionHandler {

    // HTTP 400 : erreurs de validation
    @Override
    protected ResponseEntity<Object> handleMethodArgumentNotValid(
            MethodArgumentNotValidException ex,
            HttpHeaders headers,
            HttpStatusCode status,
            WebRequest request
    ) {
        List<String> details = new ArrayList<>();

        for (ObjectError error : ex.getBindingResult().getAllErrors()) {
            details.add(error.getDefaultMessage());
        }

        ErrorResponse error =
                new ErrorResponse("Validation Failed", details);

        return new ResponseEntity<>(error, HttpStatus.BAD_REQUEST);
    }

    // HTTP 400 : erreurs fonctionnelles
    @ExceptionHandler(BusinessException.class)
    public final ResponseEntity<Object> handleBusinessException(
            BusinessException ex,
            WebRequest request
    ) {
        List<String> details = new ArrayList<>();
        details.add(ex.getLocalizedMessage());

        ErrorResponse error =
                new ErrorResponse("Functional errors", details);

        return new ResponseEntity<>(error, HttpStatus.BAD_REQUEST);
    }

    // HTTP 403 : permissions insuffisantes
    @ExceptionHandler(AccessDeniedException.class)
    public final ResponseEntity<Object> handleAccessDeniedException(
            AccessDeniedException ex,
            WebRequest request
    ) {
        ErrorResponse error = new ErrorResponse(
                "Access denied",
                List.of("Insufficient permissions")
        );

        return new ResponseEntity<>(error, HttpStatus.FORBIDDEN);
    }

    // HTTP 500 : autres erreurs techniques
    @ExceptionHandler(Exception.class)
    public final ResponseEntity<Object> handleOtherExceptions(
            Exception ex,
            WebRequest request
    ) {
        List<String> details = new ArrayList<>();
        details.add(ex.getMessage());

        ErrorResponse error = new ErrorResponse(
                "Technical error, please consult your administrator",
                details
        );

        return new ResponseEntity<>(
                error,
                HttpStatus.INTERNAL_SERVER_ERROR
        );
    }
}