package com.example.demo.mapper;

import com.example.demo.dto.ParcelaResponse;
import com.example.demo.dto.VeiculoResponse;
import com.example.demo.model.Parcela;
import com.example.demo.model.Veiculo;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface VeiculoMapper {

    VeiculoResponse toResponse(Veiculo veiculo);

    @SuppressWarnings("unused")
    ParcelaResponse toParcelaResponse(Parcela parcela);
}