package br.com.lojavirtualcp1.service;

import br.com.lojavirtualcp1.domain.Cliente;
import br.com.lojavirtualcp1.dto.ClienteRequestDTO;
import br.com.lojavirtualcp1.dto.ClienteResponseDTO;
import br.com.lojavirtualcp1.exception.BusinessException;
import br.com.lojavirtualcp1.exception.ResourceNotFoundException;
import br.com.lojavirtualcp1.repository.ClienteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ClienteService {

    @Autowired
    private ClienteRepository clienteRepository;

    public Page<ClienteResponseDTO> listar(String nome, String email, Pageable pageable) {
        String nomeFilter = nome == null ? "" : nome;
        String emailFilter = email == null ? "" : email;
        Page<Cliente> page = clienteRepository.findByNomeContainingIgnoreCaseAndEmailContainingIgnoreCase(nomeFilter, emailFilter, pageable);
        List<ClienteResponseDTO> dtoList = page.getContent().stream().map(this::toDTO).collect(Collectors.toList());
        return new PageImpl<>(dtoList, pageable, page.getTotalElements());
    }

    public ClienteResponseDTO buscarPorId(Long id) {
        Cliente c = clienteRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Cliente não encontrado"));
        return toDTO(c);
    }

    public ClienteResponseDTO criar(ClienteRequestDTO dto) {
        if (clienteRepository.existsByEmail(dto.getEmail())) {
            throw new BusinessException("email já cadastrado");
        }
        Cliente c = new Cliente();
        c.setNome(dto.getNome());
        c.setEmail(dto.getEmail());
        c.setDocumento(dto.getDocumento());
        Cliente saved = clienteRepository.save(c);
        return toDTO(saved);
    }

    public ClienteResponseDTO atualizar(Long id, ClienteRequestDTO dto) {
        Cliente existing = clienteRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Cliente não encontrado"));
        if (!existing.getEmail().equals(dto.getEmail()) && clienteRepository.existsByEmail(dto.getEmail())) {
            throw new BusinessException("email já cadastrado");
        }
        existing.setNome(dto.getNome());
        existing.setEmail(dto.getEmail());
        existing.setDocumento(dto.getDocumento());
        Cliente updated = clienteRepository.save(existing);
        return toDTO(updated);
    }

    public void excluir(Long id) {
        Cliente existing = clienteRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Cliente não encontrado"));
        clienteRepository.delete(existing);
    }

    private ClienteResponseDTO toDTO(Cliente c) {
        return new ClienteResponseDTO(c.getId(), c.getNome(), c.getEmail(), c.getDocumento());
    }
}