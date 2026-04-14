package com.example.demo.dto;

import com.example.demo.model.TipoVeiculo;

import java.math.BigDecimal;
import java.util.List;

public record VeiculoResponse(
        String nome,
        BigDecimal valor,
        String cor,
        TipoVeiculo tipo,
        List<ParcelaResponse> parcelas
) {}
