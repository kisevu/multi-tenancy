package com.ameda.kev.saasmultitenantapp.exceptions;

import lombok.*;

import java.time.LocalDateTime;

/**
 * Author: kev.Ameda
 */
@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ErrorResponse {
    private int status;
    private String message;
    private LocalDateTime timeStamp;
}
