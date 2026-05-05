package com.ameda.kev.saasmultitenantapp.responses;

import lombok.*;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;

import java.time.LocalDateTime;

/**
 * Author: kev.Ameda
 */
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Getter
@Setter
public class CategoryCreatedResponse {
    private LocalDateTime createdTime;
    private String message;
    private String description;
    private HttpHeaders httpHeaders;

    public void setHttpHeaders(HttpHeaders httpHeaders) {
        httpHeaders = new HttpHeaders();
        httpHeaders.add("status", String.valueOf(HttpStatus.CREATED.value()));
        httpHeaders.add("description", String.valueOf(HttpStatus.CREATED.value()));
        this.httpHeaders = httpHeaders;
    }

}
