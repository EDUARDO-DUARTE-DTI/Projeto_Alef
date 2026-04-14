package com.example.demo.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import java.math.BigDecimal;
import java.time.LocalDate;

public record VeiculoRequest(

        @NotNull(message = "O ID do veículo é obrigatório")
        Integer id,

        @NotNull(message = "A renda é obrigatória")
        @Positive(message = "A renda deve ser maior que zero")
        BigDecimal renda,

        @NotNull(message = "A data da simulação é obrigatória")
        LocalDate data

) {}
