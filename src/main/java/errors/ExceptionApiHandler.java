package errors;

import jakarta.validation.ConstraintViolationException;
import org.springframework.dao.DataAccessException;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.ErrorResponse;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.MissingServletRequestParameterException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

@RestControllerAdvice
public class ExceptionApiHandler {
    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ErrorResponse handleBadJson(HttpMessageNotReadableException e){
        return ErrorResponse.create(e, HttpStatus.BAD_REQUEST, "Некорректный формат JSON");
    }

    @ExceptionHandler(ConstraintViolationException.class)
    public ErrorResponse handleRequestParamValidation(ConstraintViolationException e){
        return ErrorResponse.create(e, HttpStatus.BAD_REQUEST, "Невалидные параметры запроса");
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ErrorResponse handleRequestBodyValidation(MethodArgumentNotValidException e){
        return ErrorResponse.create(e, HttpStatus.BAD_REQUEST, "Невалидные параметры запроса");
    }

    @ExceptionHandler(DataIntegrityViolationException.class)
    public ErrorResponse handleDataIntegrityViolation(DataIntegrityViolationException e){
        return ErrorResponse.create(e, HttpStatus.CONFLICT, "Нарушение целостности данных");
    }

    @ExceptionHandler(DataAccessException.class)
    public ErrorResponse handleDataAccessException(DataAccessException e){
        return ErrorResponse.create(e, HttpStatus.INTERNAL_SERVER_ERROR, "Ошибка при работе с базой данных");
    }

    @ExceptionHandler(MissingServletRequestParameterException.class)
    public ErrorResponse handleMissingParameter(MissingServletRequestParameterException e){
        return ErrorResponse.create(e, HttpStatus.BAD_REQUEST, "Отсутствует обязательный параметр запроса");
    }

    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public ErrorResponse handleTypeMismatch(MethodArgumentTypeMismatchException e){
        return ErrorResponse.create(e, HttpStatus.BAD_REQUEST, "Неверный тип параметра запроса");
    }
}
