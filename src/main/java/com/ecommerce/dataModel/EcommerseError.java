package com.ecommerce.dataModel;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;

import java.io.Serializable;

@Data
public class EcommerseError implements Serializable {

    public int errorCode;
    public String errorMessage;
    public int httpCode;

}
