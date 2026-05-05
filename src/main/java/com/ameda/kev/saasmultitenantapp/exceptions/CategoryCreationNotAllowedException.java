package com.ameda.kev.saasmultitenantapp.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

/**
 * Author: kev.Ameda
 */
@ResponseStatus( value = HttpStatus.BAD_REQUEST)
public class CategoryCreationNotAllowedException extends RuntimeException{

    public CategoryCreationNotAllowedException() {
    }

    public CategoryCreationNotAllowedException(String message) {
        super(message);
    }

    public CategoryCreationNotAllowedException(String message, Throwable cause) {
        super(message, cause);
    }
}
