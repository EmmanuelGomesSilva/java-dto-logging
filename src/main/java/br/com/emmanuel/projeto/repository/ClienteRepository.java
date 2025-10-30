package br.com.emmanuel.projeto.repository;

import br.com.emmanuel.projeto.entity.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClienteRepository extends JpaRepository<Cliente, Long> {
    boolean existsByEmail(String email);
    boolean existsByLogin(String login);

}
