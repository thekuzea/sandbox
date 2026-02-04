package com.thekuzea.sandbox.statemachine.api;

import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.thekuzea.sandbox.statemachine.order.exception.OrderNotFoundException;
import com.thekuzea.sandbox.statemachine.model.error.dto.ErrorDto;

@RestControllerAdvice
public class ExceptionMapper {

    @ResponseStatus(HttpStatus.BAD_REQUEST)
    @ExceptionHandler(exception = IllegalArgumentException.class, produces = MediaType.APPLICATION_JSON_VALUE)
    public ErrorDto handle(final IllegalArgumentException ex) {
        return ErrorDto.builder()
                .source(null)
                .description(ex.getMessage())
                .recoverable(true)
                .build();
    }

    @ResponseStatus(HttpStatus.NOT_FOUND)
    @ExceptionHandler(exception = OrderNotFoundException.class, produces = MediaType.APPLICATION_JSON_VALUE)
    public ErrorDto handle(final OrderNotFoundException ex) {
        return ErrorDto.builder()
                .source(null)
                .description(ex.getMessage())
                .recoverable(true)
                .build();
    }
}
