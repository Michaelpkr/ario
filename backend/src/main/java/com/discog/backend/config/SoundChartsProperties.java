package com.discog.backend.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Data
@Component
@ConfigurationProperties(prefix = "soundcharts")
public class SoundChartsProperties {
    private String clientId;
    private String clientSecret;
}