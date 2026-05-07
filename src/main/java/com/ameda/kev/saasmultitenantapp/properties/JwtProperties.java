package com.ameda.kev.saasmultitenantapp.properties;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

/**
 * Author: kev.Ameda
 */
@Getter
@Setter
@Configuration
@ConfigurationProperties( prefix = "app.jwt")
public class JwtProperties {
    private String privateKeyPath;
    private String publicKeyPath;
    private long accessTokenExpiration;
}
