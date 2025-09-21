package br.com.lojavirtualcp1.service;

import br.com.lojavirtualcp1.domain.Produto;
import br.com.lojavirtualcp1.dto.ProdutoRequestDTO;
import br.com.lojavirtualcp1.dto.ProdutoResponseDTO;
import br.com.lojavirtualcp1.exception.ResourceNotFoundException;
import br.com.lojavirtualcp1.repository.ProdutoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ProdutoService {

    @Autowired
    private ProdutoRepository produtoRepository;

    public Page<ProdutoResponseDTO> listar(String categoria, Boolean ativo, Pageable pageable) {
        String categoriaFilter = categoria == null ? "" : categoria;
        Page<Produto> page;
        if (ativo == null) {
            page = produtoRepository.findByCategoriaContainingIgnoreCase(categoriaFilter, pageable);
        } else {
            page = produtoRepository.findByCategoriaContainingIgnoreCaseAndAtivo(categoriaFilter, ativo, pageable);
        }
        List<ProdutoResponseDTO> dtoList = page.getContent().stream().map(this::toDTO).collect(Collectors.toList());
        return new PageImpl<>(dtoList, pageable, page.getTotalElements());
    }

    public ProdutoResponseDTO buscarPorId(Long id) {
        Produto p = produtoRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Produto não encontrado"));
        return toDTO(p);
    }

    public ProdutoResponseDTO criar(ProdutoRequestDTO dto) {
        Produto p = new Produto();
        p.setNome(dto.getNome());
        p.setPreco(dto.getPreco());
        p.setCategoria(dto.getCategoria());
        p.setDescricao(dto.getDescricao());
        p.setAtivo(dto.getAtivo() == null ? true : dto.getAtivo());
        Produto saved = produtoRepository.save(p);
        return toDTO(saved);
    }

    public ProdutoResponseDTO atualizar(Long id, ProdutoRequestDTO dto) {
        Produto existing = produtoRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Produto não encontrado"));
        existing.setNome(dto.getNome());
        existing.setPreco(dto.getPreco());
        existing.setCategoria(dto.getCategoria());
        existing.setDescricao(dto.getDescricao());
        existing.setAtivo(dto.getAtivo() == null ? existing.getAtivo() : dto.getAtivo());
        Produto updated = produtoRepository.save(existing);
        return toDTO(updated);
    }

    public void excluir(Long id) {
        Produto existing = produtoRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Produto não encontrado"));
        produtoRepository.delete(existing);
    }

    private ProdutoResponseDTO toDTO(Produto p) {
        return new ProdutoResponseDTO(p.getId(), p.getNome(), p.getPreco(), p.getCategoria(), p.getDescricao(), p.getAtivo());
    }
}