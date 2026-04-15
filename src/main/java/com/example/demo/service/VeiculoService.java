package com.example.demo.service;

import com.example.demo.dto.VeiculoRequest;
import com.example.demo.dto.VeiculoResponse;
import com.example.demo.mapper.VeiculoMapper;
import com.example.demo.model.Veiculo;
import com.example.demo.usecase.ConsultarVeiculoUseCase;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class VeiculoService {

    private final ConsultarVeiculoUseCase consultarVeiculoUseCase;
    private final VeiculoMapper veiculoMapper;


    public VeiculoResponse consultar(VeiculoRequest request) {
        Veiculo veiculo = consultarVeiculoUseCase.executar(
                request.id(),
                request.renda(),
                request.data()
        );
        return veiculoMapper.toResponse(veiculo);
    }
}
