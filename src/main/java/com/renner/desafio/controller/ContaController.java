package com.renner.desafio.controller;

import com.renner.desafio.dto.CalculoResponseDTO;
import com.renner.desafio.model.Conta;
import com.renner.desafio.service.ContaService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/contas")
@RequiredArgsConstructor
@Tag(name = "Contas", description = "Endpoints para gestão de contas de clientes")
public class ContaController {

    private final ContaService contaService;

    @PostMapping
    @Operation(summary = "Cadastrar uma nova conta")
    public ResponseEntity<Conta> cadastrar(@Valid @RequestBody Conta conta) {
        return ResponseEntity.status(HttpStatus.CREATED).body(contaService.cadastrar(conta));
    }

    @GetMapping
    @Operation(summary = "Listar todas as contas")
    public ResponseEntity<List<Conta>> listar() {
        return ResponseEntity.ok(contaService.listarTodas());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Buscar uma conta pelo ID")
    public ResponseEntity<Conta> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(contaService.buscarPorId(id));
    }

    @GetMapping("/{id}/calculos")
    @Operation(summary = "Calcular idade e salário baseado nos dados da conta")
    public ResponseEntity<CalculoResponseDTO> calcular(@PathVariable Long id) {
        return ResponseEntity.ok(contaService.calcularInformacoes(id));
    }
}
