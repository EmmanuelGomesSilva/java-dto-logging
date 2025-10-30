package br.com.emmanuel.projeto.service;

import br.com.emmanuel.projeto.dto.ContaRequestDTO;
import br.com.emmanuel.projeto.dto.ContaResponseDTO;
import br.com.emmanuel.projeto.entity.Cliente;
import br.com.emmanuel.projeto.entity.Conta;
import br.com.emmanuel.projeto.enums.StatusContaEnum;
import br.com.emmanuel.projeto.exception.RecursoNaoEncontradoException;
import br.com.emmanuel.projeto.repository.ClienteRepository;
import br.com.emmanuel.projeto.repository.ContaRepository;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@Slf4j
@AllArgsConstructor
public class ContaServiceImpl implements ContaService{
    private final ContaRepository contaRepository;
    private final ClienteRepository clienteRepository;

    @Override
    public ContaResponseDTO criar(ContaRequestDTO dto) {
        log.info("Criando nova conta para o cliente com id: {}", dto.getClienteId());
        Cliente cliente = clienteRepository.findById(dto.getClienteId())
                .orElseThrow(() -> {
                    log.warn("erro: cliente com ID: {} não encontrado", dto.getClienteId());
                    return new RecursoNaoEncontradoException("Cliente não encontrado");
                });
        Conta conta = new Conta();

        conta.setCliente(cliente);
        conta.setNumeroConta(dto.getNumeroConta());
        conta.setAgencia(dto.getAgencia());
        conta.setSaldo(dto.getSaldo());
        conta.setTipoConta(dto.getTipoConta());
        conta.setStatusConta(StatusContaEnum.ATIVA);
        conta.setDataAbertura(dto.getDataAbertura());

        Conta saved = contaRepository.save(conta);
        log.info("Conta criada com ID: {}", saved.getId());

        return new ContaResponseDTO(
                saved.getId(),
                saved.getNumeroConta(),
                saved.getAgencia(),
                saved.getSaldo(),
                saved.getTipoConta(),
                saved.getStatusConta(),
                saved.getDataAbertura()
        );
    }

    @Override
    public List<ContaResponseDTO> listar() {
        log.info("Listagem de contas");
        List<Conta> contas = contaRepository.findAll();
        log.info("Listando todas as contas - total encontrado: {}", contas.size());
        List<ContaResponseDTO> responseList = new ArrayList<>();

        for (Conta c:  contas){

            responseList.add(new ContaResponseDTO(
                    c.getId(),
                    c.getNumeroConta(),
                    c.getAgencia(),
                    c.getSaldo(),
                    c.getTipoConta(),
                    c.getStatusConta(),
                    c.getDataAbertura()
            ));

        }
        log.info("listagem concluída");
        return responseList;
    }

    @Override
    public ContaResponseDTO atualizar(Long id, ContaRequestDTO dto) {
        log.info("Tentando atualizar conta com ID: {}", id);
        Conta existente = contaRepository.findById(id)
                .orElseThrow(() -> {
                    log.warn("Conta con ID: {} não encontrada", id);
                    return new RecursoNaoEncontradoException("Conta não encontrada.");
                });

        existente.setNumeroConta(dto.getNumeroConta());
        existente.setAgencia(dto.getAgencia());
        existente.setSaldo(dto.getSaldo());
        existente.setTipoConta(dto.getTipoConta());
        existente.setStatusConta(dto.getStatusConta());
        existente.setDataAbertura(dto.getDataAbertura());

        Conta saved = contaRepository.save(existente);
        log.info("Conta com ID: {} atualizada com sucesso", saved.getId());

        return new ContaResponseDTO(
                saved.getId(),
                saved.getNumeroConta(),
                saved.getAgencia(),
                saved.getSaldo(),
                saved.getTipoConta(),
                saved.getStatusConta(),
                saved.getDataAbertura()
        );
    }

    @Override
    public void deletar(Long id) {
        log.info("Tentando deletar conta com ID: {}", id);
        Conta existente = contaRepository.findById(id)
                .orElseThrow(() -> {
                    log.warn("Conta com ID: {} não encontrada", id);
                    return new RecursoNaoEncontradoException("Conta não encontrada.");
                });
       contaRepository.delete(existente);
       log.info("Conta com ID: {} delatada com sucesso", existente.getId());

    }
}
