package com.example.demo.config;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;
import org.springframework.validation.annotation.Validated;

@Getter
@Setter
@Validated
@Configuration
@ConfigurationProperties(prefix = "aws")
public class AwsProperties {

    private Credentials credentials = new Credentials();
    private Sqs sqs = new Sqs();

    @Getter
    @Setter
    public static class Credentials {
        @NotBlank
        private String accessKey;
        @NotBlank
        private String secretKey;
    }

    @Getter
    @Setter
    public static class Sqs {
        @NotBlank
        private String queueName;
        @NotBlank
        private String endpoint;
        @NotBlank
        private String region;
    }
}
