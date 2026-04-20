package com.example.demo.messaging;

import com.example.demo.config.AwsProperties;
import com.example.demo.dto.VeiculoResponse;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import software.amazon.awssdk.services.sqs.SqsClient;
import software.amazon.awssdk.services.sqs.model.GetQueueUrlRequest;
import software.amazon.awssdk.services.sqs.model.SendMessageRequest;

@Slf4j
@Component
@RequiredArgsConstructor
public class SqsMessagePublisher implements MessagePublisher<VeiculoResponse> {

    private final SqsClient sqsClient;
    private final ObjectMapper objectMapper;
    private final AwsProperties awsProperties;

    @Override
    public void publish(VeiculoResponse payload) {
        try {
            String queueUrl = resolveQueueUrl();
            String messageBody = objectMapper.writeValueAsString(payload);

            sqsClient.sendMessage(
                    SendMessageRequest.builder()
                            .queueUrl(queueUrl)
                            .messageBody(messageBody)
                            .build()
            );

            log.info("✅ Simulação enviada para a fila [{}]: {}",
                    awsProperties.getSqs().getQueueName(), messageBody);

        } catch (JsonProcessingException e) {
            log.error("❌ Erro ao serializar payload: {}", e.getMessage(), e);
            throw new MessagePublishException("Falha na serialização", e);

        } catch (Exception e) {
            log.error("❌ Erro ao enviar para SQS: {}", e.getMessage(), e);
            throw new MessagePublishException("Falha ao publicar na fila", e);
        }
    }

    private String resolveQueueUrl() {
        return sqsClient.getQueueUrl(
                GetQueueUrlRequest.builder()
                        .queueName(awsProperties.getSqs().getQueueName())
                        .build()
        ).queueUrl();
    }
}