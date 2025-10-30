package br.com.emmanuel.projeto.controller;

import br.com.emmanuel.projeto.dto.ClienteRequestDTO;
import br.com.emmanuel.projeto.dto.ClienteResponseDTO;
import br.com.emmanuel.projeto.service.ClienteServiceImpl;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("/clientes")
public class ClienteController {
    private final ClienteServiceImpl service;

    @PostMapping
    @Operation(summary = "Cria um novo cliente")
    public ResponseEntity<ClienteResponseDTO> criarCliente(@RequestBody @Valid ClienteRequestDTO request){
        ClienteResponseDTO response = service.criar(request); // chamo o service
        return ResponseEntity.ok(response); // retorno para o front
    }

    @GetMapping
    @Operation(summary = "Lista todos os clientes")
    public ResponseEntity<List<ClienteResponseDTO>> listarUsuarios(){
        List<ClienteResponseDTO> responseList = service.listar();
        return ResponseEntity.ok(responseList);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Atualiza cliente por ID")
    public ResponseEntity<ClienteResponseDTO> atualizarcliente(@PathVariable Long id, @RequestBody @Valid ClienteRequestDTO request){
        ClienteResponseDTO response = service.atualizar(id, request);
        return ResponseEntity.ok(response);

    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Deleta cliente por ID")
    public ResponseEntity<Void> deletarCliente(@PathVariable Long id){
        service.deletar(id);
        return ResponseEntity.noContent().build();
    }
}
