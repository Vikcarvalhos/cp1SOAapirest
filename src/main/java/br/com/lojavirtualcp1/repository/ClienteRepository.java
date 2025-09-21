package br.com.lojavirtualcp1.repository;

import br.com.lojavirtualcp1.domain.Cliente;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClienteRepository extends JpaRepository<Cliente, Long> {
    boolean existsByEmail(String email);
    Page<Cliente> findByNomeContainingIgnoreCaseAndEmailContainingIgnoreCase(String nome, String email, Pageable pageable);
}