package com.ecommerce.validation;

import com.ecommerce.validation.EcommerseException;
import com.ecommerce.dataModel.EcommerseError;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(EcommerseException.class)
    public ResponseEntity<EcommerseError> handleEcommerseException(EcommerseException ex) {
        EcommerseError errorResponse = ex.getEcommerseError();
        return new ResponseEntity<>(errorResponse, HttpStatus.valueOf(errorResponse.getHttpCode()));
    }
}
