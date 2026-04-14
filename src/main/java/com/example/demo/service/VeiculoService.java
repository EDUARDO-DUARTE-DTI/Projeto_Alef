package com.example.demo.service;

import com.example.demo.dto.VeiculoRequest;
import com.example.demo.dto.VeiculoResponse;
import com.example.demo.mapper.VeiculoMapper;
import com.example.demo.model.Veiculo;
import com.example.demo.usecase.ConsultarVeiculoUseCase;
import org.springframework.stereotype.Service;

@Service
public class VeiculoService {

    private final ConsultarVeiculoUseCase consultarVeiculoUseCase;
    private final VeiculoMapper veiculoMapper;

    public VeiculoService(ConsultarVeiculoUseCase consultarVeiculoUseCase, VeiculoMapper veiculoMapper) {
        this.consultarVeiculoUseCase = consultarVeiculoUseCase;
        this.veiculoMapper = veiculoMapper;
    }

    public VeiculoResponse consultar(VeiculoRequest request) {
        Veiculo veiculo = consultarVeiculoUseCase.executar(
                request.id(),
                request.renda(),
                request.data()
        );
        return veiculoMapper.toResponse(veiculo);
    }
}
