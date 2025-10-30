package br.com.emmanuel.projeto.controller;


import br.com.emmanuel.projeto.dto.ContaRequestDTO;
import br.com.emmanuel.projeto.dto.ContaResponseDTO;
import br.com.emmanuel.projeto.service.ContaServiceImpl;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("/contas")
public class ContaController {
    private final ContaServiceImpl service;

    @PostMapping
    @Operation(summary = "Cria uma nova conta")
    public ResponseEntity<ContaResponseDTO> criarConta(@RequestBody @Valid ContaRequestDTO dto){
        ContaResponseDTO response = service.criar(dto);
        return ResponseEntity.ok(response);
    }

    @GetMapping
    @Operation(summary = "Lista todas as contas")
    public ResponseEntity<List<ContaResponseDTO>> listarContas(){
        List<ContaResponseDTO> responseList = service.listar();
        return ResponseEntity.ok(responseList);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Atualiza conta por ID")
    public ResponseEntity<ContaResponseDTO> atualizarConta(@PathVariable Long id, @RequestBody @Valid ContaRequestDTO dto){
        ContaResponseDTO response = service.atualizar(id, dto);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Deleta conta por ID")
    public ResponseEntity<Void> deletarConta(@PathVariable Long id){
        service.deletar(id);
        return ResponseEntity.noContent().build();
    }
}
