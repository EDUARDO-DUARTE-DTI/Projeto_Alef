package com.example.demo.service;

import com.example.demo.dto.VeiculoRequest;
import com.example.demo.dto.VeiculoResponse;
import com.example.demo.mapper.VeiculoMapper;
import com.example.demo.messaging.MessagePublisher;
import com.example.demo.model.Veiculo;
import com.example.demo.usecase.ConsultarVeiculoUseCase;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class VeiculoService {

    private final ConsultarVeiculoUseCase consultarVeiculoUseCase;
    private final VeiculoMapper veiculoMapper;
    private final MessagePublisher<VeiculoResponse> messagePublisher;

    public VeiculoService(
            ConsultarVeiculoUseCase consultarVeiculoUseCase,
            VeiculoMapper veiculoMapper,
            MessagePublisher<VeiculoResponse> messagePublisher
    ) {
        this.consultarVeiculoUseCase = consultarVeiculoUseCase;
        this.veiculoMapper = veiculoMapper;
        this.messagePublisher = messagePublisher;
    }

    public VeiculoResponse consultar(VeiculoRequest request) {
        Veiculo veiculo = consultarVeiculoUseCase.executar(
                request.id(),
                request.renda(),
                request.data()
        );

        VeiculoResponse response = veiculoMapper.toResponse(veiculo);

        messagePublisher.publish(response);

        log.info("📋 Resultado da simulação: {}", response);

        return response;
    }
}