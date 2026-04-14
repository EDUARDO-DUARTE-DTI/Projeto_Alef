package com.example.demo.model;

import java.math.BigDecimal;
import java.util.List;

public record Veiculo(
        String nome,
        BigDecimal valor,
        String cor,
        TipoVeiculo tipo,
        List<Parcela> parcelas
) {}
