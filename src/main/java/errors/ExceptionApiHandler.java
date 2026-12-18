package errors;

import jakarta.validation.ConstraintViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.ErrorResponse;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class ExceptionApiHandler {
    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ErrorResponse handleBadJson(HttpMessageNotReadableException e){
        return ErrorResponse.create(e, HttpStatus.BAD_REQUEST, "Некорректный формат JSON или несоответствующий тип данных параметров");
    }

    @ExceptionHandler(ConstraintViolationException.class)
    public ErrorResponse handleRequestParamValidation(ConstraintViolationException e){
        return ErrorResponse.create(e, HttpStatus.BAD_REQUEST, "Невалидные параметры запроса");
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ErrorResponse handleRequestBodyValidation(MethodArgumentNotValidException e){
        return ErrorResponse.create(e, HttpStatus.BAD_REQUEST, "Невалидные параметры запроса");
    }
}
