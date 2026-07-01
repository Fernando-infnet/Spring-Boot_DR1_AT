package com.example.clinica.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.clinica.dto.ConsultaRequest;
import com.example.clinica.dto.MedicoAtendimentoResponse;
import com.example.clinica.model.Consulta;
import com.example.clinica.service.ConsultaService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/consultas")
public class ConsultaController {

    private final ConsultaService consultaService;

    public ConsultaController(ConsultaService consultaService) {
        this.consultaService = consultaService;
    }

    @PostMapping
    public ResponseEntity<Consulta> cadastrar(@Valid @RequestBody ConsultaRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(consultaService.cadastrar(request));
    }

    @GetMapping("/medicos-mais-atendidos")
    public ResponseEntity<List<MedicoAtendimentoResponse>> listarMedicosMaisAtendidos() {
        return ResponseEntity.ok(consultaService.listarMedicosMaisAtendidos());
    }
}
