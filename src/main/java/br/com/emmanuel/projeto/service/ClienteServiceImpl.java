package br.com.emmanuel.projeto.service;

import br.com.emmanuel.projeto.dto.ClienteRequestDTO;
import br.com.emmanuel.projeto.dto.ClienteResponseDTO;
import br.com.emmanuel.projeto.entity.Cliente;
import br.com.emmanuel.projeto.exception.DadosDuplicadosException;
import br.com.emmanuel.projeto.exception.RecursoNaoEncontradoException;
import br.com.emmanuel.projeto.repository.ClienteRepository;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
@Slf4j
@Service
@AllArgsConstructor
public class ClienteServiceImpl implements ClienteService {
    private final ClienteRepository repository;

    @Override
    public ClienteResponseDTO criar(ClienteRequestDTO dto) {
        log.info("Criando novo cliente com login: {}", dto.getLogin());

        if (repository.existsByEmail(dto.getEmail()) || repository.existsByLogin(dto.getLogin())){
            log.warn("Tentativa de criar cliente com e-mail ou login duplicado: {}", dto.getLogin());
            throw new DadosDuplicadosException("E-mail ou login já cadastrado");
        }

        Cliente entity = new Cliente();

        entity.setNome(dto.getNome());
        entity.setLogin(dto.getLogin());
        entity.setSenha(dto.getSenha());
        entity.setEmail(dto.getEmail());

        Cliente saved = repository.save(entity);
        log.info("Cliente criado com ID: {}", saved.getId());

        return new ClienteResponseDTO(
                saved.getId(),
                saved.getNome(),
                saved.getLogin(),
                saved.getEmail()
        );

    }

    @Override
    public List<ClienteResponseDTO> listar() {
        log.info("Listagem de clientes");
        List<Cliente> clientes = repository.findAll();
        log.info("Listando todos os clientes - total encontrado: {}", clientes.size());

        List<ClienteResponseDTO> responseList = new ArrayList<>();

        for (Cliente c: clientes){

            responseList.add(new ClienteResponseDTO(
                    c.getId(),
                    c.getNome(),
                    c.getLogin(),
                    c.getEmail()

            ));
        }
        log.info("Listagem concluída");
        return responseList;
    }

    @Override
    public ClienteResponseDTO atualizar(Long id, ClienteRequestDTO dto) {
        log.info("Tentando atualizar cliente com ID: {}", id);
        Cliente existente = repository.findById(id)
                .orElseThrow(() -> {
                    log.warn("Cliente com ID: {} não encontrado", id );
                    return new RecursoNaoEncontradoException("Cliente não encontrado");
                }) ;

        existente.setNome(dto.getNome());
        existente.setLogin(dto.getLogin());
        existente.setEmail(dto.getEmail());

        Cliente saved = repository.save(existente);
        log.info("Cliente com ID: {} atualizado com sucesso", saved.getId());

        return new ClienteResponseDTO(
                saved.getId(),
                saved.getNome(),
                saved.getLogin(),
                saved.getEmail()

        );
    }

    @Override
    public void deletar(Long id) {
        log.info("Tentando deletar cliente com ID: {}", id);
        Cliente existente = repository.findById(id)
                .orElseThrow(() -> {
                    log.warn("Cliente com ID {} não encontrado", id);
                    return new RecursoNaoEncontradoException("cliente com id " + id + " não encontrado.");
                });
        repository.delete(existente);
        log.info("Cliente com ID: {} deletado com sucesso", existente.getId());
    }
}
