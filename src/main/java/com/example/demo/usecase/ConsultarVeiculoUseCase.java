package com.example.demo.usecase;

import com.example.demo.exception.DataInvalidaException;
import com.example.demo.exception.RendaInsuficienteException;
import com.example.demo.exception.VeiculoNaoEncontradoException;
import com.example.demo.model.Parcela;
import com.example.demo.model.TipoVeiculo;
import com.example.demo.model.Veiculo;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.util.Comparator;
import java.util.List;
@Slf4j
@Component
public class ConsultarVeiculoUseCase {

    private static final List<Integer> PLANOS_PARCELAS = List.of(12, 24, 36, 48, 60);
    private static final BigDecimal PERCENTUAL_MINIMO_RENDA = new BigDecimal("0.20");

    public Veiculo executar(Integer id, BigDecimal renda, LocalDate data) {
        log.info("Executando consulta de veículo com ID: {}, Renda: {}, Data: {}", id, renda, data);
        if (data.isAfter(LocalDate.now())) {
            throw new DataInvalidaException("Data inválida: não é permitida data futura");
        }

        VeiculoDados dadosVeiculo = resolverVeiculo(id);

        BigDecimal rendaMinima = dadosVeiculo.valor().multiply(PERCENTUAL_MINIMO_RENDA);
        if (renda.compareTo(rendaMinima) < 0) {
            throw new RendaInsuficienteException(
                    "Renda insuficiente para financiar o veículo: " + dadosVeiculo.nome());
        }

        List<Parcela> parcelas = PLANOS_PARCELAS.stream()
                .map(n -> new Parcela(n,
                        dadosVeiculo.valor().divide(new BigDecimal(n), 2, RoundingMode.HALF_UP)))
                .sorted(Comparator.comparing(Parcela::valorParcela).reversed())
                .toList();

        return new Veiculo(
                dadosVeiculo.nome(),
                dadosVeiculo.valor(),
                dadosVeiculo.cor(),
                dadosVeiculo.tipo(),
                parcelas
        );
    }

    private VeiculoDados resolverVeiculo(Integer id) {
        return switch (id) {
            case 12 -> new VeiculoDados("HRV",        new BigDecimal("130000.00"), "Prata",  TipoVeiculo.CARRO);
            case 15 -> new VeiculoDados("Honda FIT",  new BigDecimal("85000.00"),  "Branco", TipoVeiculo.CARRO);
            case 29 -> new VeiculoDados("CIVIC",      new BigDecimal("155000.00"), "Preto",  TipoVeiculo.CARRO);
            default -> throw new VeiculoNaoEncontradoException(
                    "Veículo não encontrado para o ID: " + id);
        };
    }

    private record VeiculoDados(String nome, BigDecimal valor, String cor, TipoVeiculo tipo) {}
}
