package com.example.demo.controller;

import com.example.demo.dto.VeiculoResponse;
import com.example.demo.exception.GlobalExceptionHandler;
import com.example.demo.exception.VeiculoNaoEncontradoException;
import com.example.demo.model.TipoVeiculo;
import com.example.demo.service.VeiculoService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import java.math.BigDecimal;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@ExtendWith(MockitoExtension.class)
class VeiculoControllerTest {

    @Mock
    private VeiculoService veiculoService;

    @InjectMocks
    private VeiculoController veiculoController;

    private MockMvc mockMvc;

    @BeforeEach
    void setUp() {
        mockMvc = MockMvcBuilders
                .standaloneSetup(veiculoController)
                .setControllerAdvice(new GlobalExceptionHandler())
                .build();
    }

    @Test
    void deveRetornar200QuandoRequestValida() throws Exception {
        // Arrange
        VeiculoResponse response = new VeiculoResponse(
                "HRV", new BigDecimal("130000.00"), "Prata", TipoVeiculo.CARRO, List.of());

        when(veiculoService.consultar(any())).thenReturn(response);

        String requestJson = """
                {
                    "id": 12,
                    "renda": 50000.00,
                    "data": "2026-04-14"
                }
                """;

        // Act & Assert
        mockMvc.perform(post("/api/veiculos/consultar")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(requestJson))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.nome").value("HRV"))
                .andExpect(jsonPath("$.cor").value("Prata"))
                .andExpect(jsonPath("$.tipo").value("CARRO"));
    }

    @Test
    void deveRetornar404QuandoVeiculoNaoEncontrado() throws Exception {
        // Arrange
        when(veiculoService.consultar(any()))
                .thenThrow(new VeiculoNaoEncontradoException("Veículo não encontrado para o ID: 99"));

        String requestJson = """
                {
                    "id": 99,
                    "renda": 50000.00,
                    "data": "2026-04-14"
                }
                """;

        // Act & Assert
        mockMvc.perform(post("/api/veiculos/consultar")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(requestJson))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.status").value(404))
                .andExpect(jsonPath("$.mensagem").value("Veículo não encontrado para o ID: 99"));
    }

    @Test
    void deveRetornar400QuandoCamposObrigatoriosForemNulos() throws Exception {
        // Arrange
        String requestInvalida = "{}";

        // Act & Assert
        mockMvc.perform(post("/api/veiculos/consultar")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(requestInvalida))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.status").value(400));
    }
}
