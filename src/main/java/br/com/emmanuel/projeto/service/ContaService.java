package br.com.emmanuel.projeto.service;

import br.com.emmanuel.projeto.dto.ContaRequestDTO;
import br.com.emmanuel.projeto.dto.ContaResponseDTO;

import java.util.List;

public interface ContaService {

    ContaResponseDTO criar(ContaRequestDTO dto);
    List<ContaResponseDTO> listar();
    ContaResponseDTO atualizar(Long id, ContaRequestDTO dto);
    void deletar(Long id);
}
