package com.example.demo.config;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import software.amazon.awssdk.auth.credentials.AwsBasicCredentials;
import software.amazon.awssdk.auth.credentials.StaticCredentialsProvider;
import software.amazon.awssdk.regions.Region;
import software.amazon.awssdk.services.sqs.SqsClient;

import java.net.URI;

@Slf4j
@Configuration
@RequiredArgsConstructor
public class SqsConfig {

    private final AwsProperties awsProperties;

    @Bean
    public SqsClient sqsClient() {
        var credentials = awsProperties.getCredentials();
        var sqs = awsProperties.getSqs();

        log.info("Inicializando SqsClient → endpoint={}, region={}",
                sqs.getEndpoint(), sqs.getRegion());

        return SqsClient.builder()
                .endpointOverride(URI.create(sqs.getEndpoint()))
                .region(Region.of(sqs.getRegion()))
                .credentialsProvider(
                        StaticCredentialsProvider.create(
                                AwsBasicCredentials.create(
                                        credentials.getAccessKey(),
                                        credentials.getSecretKey()
                                )
                        )
                )
                .build();
    }
}