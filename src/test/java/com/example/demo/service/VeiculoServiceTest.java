package com.example.demo.service;

import com.example.demo.dto.VeiculoRequest;
import com.example.demo.dto.VeiculoResponse;
import com.example.demo.mapper.VeiculoMapper;
import com.example.demo.messaging.MessagePublisher;
import com.example.demo.model.TipoVeiculo;
import com.example.demo.model.Veiculo;
import com.example.demo.usecase.ConsultarVeiculoUseCase;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class VeiculoServiceTest {

    @Mock
    private ConsultarVeiculoUseCase consultarVeiculoUseCase;

    @Mock
    private VeiculoMapper veiculoMapper;

    @Mock
    private MessagePublisher<VeiculoResponse> messagePublisher;

    @InjectMocks
    private VeiculoService veiculoService;

    @Test
    void deveOrquestrarUseCaseEMapperCorretamente() {
        // Arrange
        LocalDate data = LocalDate.now();
        VeiculoRequest request = new VeiculoRequest(12, new BigDecimal("50000.00"), data);

        Veiculo veiculoMock = new Veiculo("HRV", new BigDecimal("130000.00"), "Prata", TipoVeiculo.CARRO, List.of());
        VeiculoResponse responseMock = new VeiculoResponse("HRV", new BigDecimal("130000.00"), "Prata", TipoVeiculo.CARRO, List.of());

        when(consultarVeiculoUseCase.executar(12, new BigDecimal("50000.00"), data)).thenReturn(veiculoMock);
        when(veiculoMapper.toResponse(veiculoMock)).thenReturn(responseMock);

        // Act
        VeiculoResponse resultado = veiculoService.consultar(request);

        // Assert
        assertNotNull(resultado);
        assertEquals("HRV", resultado.nome());
        verify(consultarVeiculoUseCase).executar(12, new BigDecimal("50000.00"), data);
        verify(veiculoMapper).toResponse(veiculoMock);
        verify(messagePublisher).publish(responseMock);
    }

    @Test
    void deveRepassarDadosDaRequestParaOUseCase() {
        // Arrange
        LocalDate data = LocalDate.now();
        VeiculoRequest request = new VeiculoRequest(29, new BigDecimal("60000.00"), data);

        Veiculo veiculoMock = new Veiculo("CIVIC", new BigDecimal("155000.00"), "Preto", TipoVeiculo.CARRO, List.of());
        VeiculoResponse responseMock = new VeiculoResponse("CIVIC", new BigDecimal("155000.00"), "Preto", TipoVeiculo.CARRO, List.of());

        when(consultarVeiculoUseCase.executar(29, new BigDecimal("60000.00"), data)).thenReturn(veiculoMock);
        when(veiculoMapper.toResponse(veiculoMock)).thenReturn(responseMock);

        // Act
        VeiculoResponse resultado = veiculoService.consultar(request);

        // Assert
        assertEquals("CIVIC", resultado.nome());
        assertEquals(TipoVeiculo.CARRO, resultado.tipo());
    }
}
