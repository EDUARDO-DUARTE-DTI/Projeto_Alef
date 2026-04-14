package com.example.demo.controller;

import com.example.demo.dto.VeiculoRequest;
import com.example.demo.dto.VeiculoResponse;
import com.example.demo.service.VeiculoService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/veiculos")
public class VeiculoController {

    private final VeiculoService veiculoService;

    public VeiculoController(VeiculoService veiculoService) {
        this.veiculoService = veiculoService;
    }

    @PostMapping("/consultar")
    public ResponseEntity<VeiculoResponse> consultar(@RequestBody @Valid VeiculoRequest request) {
        VeiculoResponse response = veiculoService.consultar(request);
        return ResponseEntity.ok(response);
    }
}
