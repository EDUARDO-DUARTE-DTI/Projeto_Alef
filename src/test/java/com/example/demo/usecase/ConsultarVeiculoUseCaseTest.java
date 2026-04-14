package com.example.demo.usecase;

import com.example.demo.exception.DataInvalidaException;
import com.example.demo.exception.RendaInsuficienteException;
import com.example.demo.exception.VeiculoNaoEncontradoException;
import com.example.demo.model.TipoVeiculo;
import com.example.demo.model.Veiculo;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class ConsultarVeiculoUseCaseTest {

    private ConsultarVeiculoUseCase useCase;

    @BeforeEach
    void setUp() {
        useCase = new ConsultarVeiculoUseCase();
    }

    @Test
    void deveRetornarHRVQuandoIdFor12() {
        Integer id = 12;
        BigDecimal renda = new BigDecimal("50000.00");
        LocalDate data = LocalDate.now();

        Veiculo resultado = useCase.executar(id, renda, data);

        assertEquals("HRV", resultado.nome());
        assertEquals(new BigDecimal("130000.00"), resultado.valor());
        assertEquals("Prata", resultado.cor());
        assertEquals(TipoVeiculo.CARRO, resultado.tipo());
    }

    @Test
    void deveRetornarHondaFitQuandoIdFor15() {
        Integer id = 15;
        BigDecimal renda = new BigDecimal("30000.00");
        LocalDate data = LocalDate.now();

        Veiculo resultado = useCase.executar(id, renda, data);

        assertEquals("Honda FIT", resultado.nome());
        assertEquals(new BigDecimal("85000.00"), resultado.valor());
        assertEquals("Branco", resultado.cor());
        assertEquals(TipoVeiculo.CARRO, resultado.tipo());
    }

    @Test
    void deveRetornarCivicQuandoIdFor29() {
        Integer id = 29;
        BigDecimal renda = new BigDecimal("60000.00");
        LocalDate data = LocalDate.now();

        Veiculo resultado = useCase.executar(id, renda, data);

        assertEquals("CIVIC", resultado.nome());
        assertEquals(new BigDecimal("155000.00"), resultado.valor());
        assertEquals("Preto", resultado.cor());
        assertEquals(TipoVeiculo.CARRO, resultado.tipo());
    }

    @Test
    void deveLancarExcecaoQuandoIdNaoEncontrado() {
        Integer idInexistente = 99;
        BigDecimal renda = new BigDecimal("50000.00");
        LocalDate data = LocalDate.now();

        assertThrows(VeiculoNaoEncontradoException.class,
                () -> useCase.executar(idInexistente, renda, data));
    }

    @Test
    void deveLancarExcecaoQuandoDataForFutura() {
        Integer id = 12;
        BigDecimal renda = new BigDecimal("50000.00");
        LocalDate dataFutura = LocalDate.now().plusDays(1);

        assertThrows(DataInvalidaException.class,
                () -> useCase.executar(id, renda, dataFutura));
    }

    @Test
    void deveLancarExcecaoQuandoRendaForInsuficiente() {
        Integer id = 12;
        BigDecimal rendaBaixa = new BigDecimal("1000.00");
        LocalDate data = LocalDate.now();

        assertThrows(RendaInsuficienteException.class,
                () -> useCase.executar(id, rendaBaixa, data));
    }

    @Test
    void deveRetornarParcelasEmOrdemDecrescente() {
        Integer id = 12;
        BigDecimal renda = new BigDecimal("50000.00");
        LocalDate data = LocalDate.now();

        Veiculo resultado = useCase.executar(id, renda, data);

        var parcelas = resultado.parcelas();
        assertTrue(parcelas.getFirst().valorParcela()
                .compareTo(parcelas.getLast().valorParcela()) > 0);
    }

    @Test
    void deveGerarCincoPlanosDeParcelamento() {
        Integer id = 15;
        BigDecimal renda = new BigDecimal("30000.00");
        LocalDate data = LocalDate.now();

        Veiculo resultado = useCase.executar(id, renda, data);

        assertEquals(5, resultado.parcelas().size());
    }
}
