package br.com.emmanuel.projeto.repository;

import br.com.emmanuel.projeto.entity.Conta;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ContaRepository extends JpaRepository<Conta, Long> {
}
