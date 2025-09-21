package br.com.lojavirtualcp1.repository;

import br.com.lojavirtualcp1.domain.Produto;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProdutoRepository extends JpaRepository<Produto, Long> {
    Page<Produto> findByCategoriaContainingIgnoreCase(String categoria, Pageable pageable);
    Page<Produto> findByCategoriaContainingIgnoreCaseAndAtivo(String categoria, Boolean ativo, Pageable pageable);
}