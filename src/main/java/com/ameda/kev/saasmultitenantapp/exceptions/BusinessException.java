package com.ameda.kev.saasmultitenantapp.exceptions;

import lombok.Getter;

/**
 * Author: kev.Ameda
 */
@Getter
public class BusinessException extends RuntimeException {

    private final String message;

    public BusinessException(String message) {
        super(message);
        this.message = message;
    }

}
