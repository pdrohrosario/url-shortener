package rosario.url_shortener.config.exception;

import java.time.LocalDateTime;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;

@RestControllerAdvice
public class CustomExceptionHandler {
    
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<AppErrorMessage> handleValidationExceptions(MethodArgumentNotValidException ex,
            WebRequest request) {

        StringBuilder strBuilder = new StringBuilder();
        ex.getBindingResult().getAllErrors().forEach((error) -> {
            String message = error.getDefaultMessage();
            strBuilder.append(String.format("%s", message));
        });

        AppErrorMessage errorDetails = new AppErrorMessage(
                strBuilder.toString(),
                request.getDescription(false),
                LocalDateTime.now());

        return new ResponseEntity<>(errorDetails, HttpStatus.BAD_REQUEST);
    }

    // @ExceptionHandler(UserAlreadyExistException.class)
    // public ResponseEntity<ErrorDetails> handleUserAlreadyExistException(UserAlreadyExistException ex, WebRequest request) {
    //     ErrorDetails errorDetails = new ErrorDetails(
    //             new Date(),
    //             ex.getMessage(),
    //             request.getDescription(false)
    //     );
    //     return new ResponseEntity<>(errorDetails, HttpStatus.BAD_REQUEST);
    // }
}
