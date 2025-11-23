package com.ecommerce.validation;

import com.ecommerce.dataModel.EcommerseError;

public class EcommerseException extends RuntimeException {
    private final EcommerseError ecommerseError;

    public EcommerseException(EcommerseError ecommerseError) {
        super(ecommerseError.getErrorMessage()); // Setting exception message
        this.ecommerseError = ecommerseError;
    }

    public EcommerseError getEcommerseError() {
        return ecommerseError;
    }

    public static EcommerseException throwException(String message, int httpCode, int errorCode) {
        EcommerseError error = new EcommerseError();
        error.setErrorCode(errorCode);
        error.setErrorMessage(message);
        error.setHttpCode(httpCode);
        return new EcommerseException(error);
    }
}
