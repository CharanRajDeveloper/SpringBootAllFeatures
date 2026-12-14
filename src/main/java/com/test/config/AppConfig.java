package com.test.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;
import org.springframework.util.unit.DataSize;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Component
@ConfigurationProperties(prefix = "com")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class AppConfig {
	private String username;
	private Dev dev;
    private Qa qa;
    private String program;
    private DataSize minFileSize;
	private DataSize maxFileSize;
	private String fileUploadPath;
    @Data
    @AllArgsConstructor
    @NoArgsConstructor
    public static class Dev {
        private String username;
        // Getter and Setter
    }

    @Data
    @AllArgsConstructor
    @NoArgsConstructor
    public static class Qa {
        private String username;
        // Getter and Setter
    }
}
