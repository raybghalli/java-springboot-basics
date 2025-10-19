package com.cts.productapp.exceptions;

import com.cts.productapp.dto.ErrorResponseDTO;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDate;

@RestControllerAdvice
public class ProductControllerExceptionHandler {

    @ExceptionHandler(RecordNotFoundException.class)
    public ResponseEntity<ErrorResponseDTO> handleRecordNotFoundException(RecordNotFoundException recordNotFoundException, HttpServletRequest httpServletRequest) {
        var status = HttpStatus.NOT_FOUND;
        var errorResponseDto = new ErrorResponseDTO(
                LocalDate.now(),
                status.value(),
                status.getReasonPhrase(),
                recordNotFoundException.getMessage(),
                httpServletRequest.getRequestURI()
        );

        return ResponseEntity.status(status).body(errorResponseDto);
    }
}
