package br.com.cefet.plantex.service;


import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.com.cefet.plantex.dto.FornecedorDTO;
import br.com.cefet.plantex.model.Fornecedor;
import br.com.cefet.plantex.repository.FornecedorRepository;
import jakarta.persistence.EntityNotFoundException;

@Service
public class FornecedorService {
    
    @Autowired
    private FornecedorRepository repository;

    
    public List<FornecedorDTO> findAll() {
        return repository.findAll()
                .stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    public FornecedorDTO findById(Integer id) {
        return repository.findById(id)
                .map(this::toDTO)
                .orElseThrow(() -> new EntityNotFoundException("Fornecedor não encontrado"));
    }

    public FornecedorDTO save(FornecedorDTO dto) {
        Fornecedor entidade = toEntity(dto);
        return toDTO(repository.save(entidade));
    }

    public FornecedorDTO update(Integer id, FornecedorDTO dto) {
        Fornecedor existente = repository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Fornecedor não encontrado"));

        existente.setNome(dto.getNome());
        existente.setCnpj(dto.getCnpj());
        existente.setEmail(dto.getEmail());
        existente.setEndereco(dto.getEndereco());
        existente.setTelefone(dto.getTelefone());

        return toDTO(repository.save(existente));
    }

    public boolean delete(Integer id) {
        Fornecedor Fornecedor = repository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Fornecedor não encontrado"));
        repository.delete(Fornecedor);
        return true;
    }

    public FornecedorDTO toDTO(Fornecedor a) {
        FornecedorDTO dto = new FornecedorDTO();
        if (a.getId() != null) {
            dto.setId(a.getId());
        }

        dto.setNome(a.getNome());
        dto.setCnpj(a.getCnpj());
        dto.setEmail(a.getEmail());
        dto.setEndereco(a.getEndereco());
        dto.setTelefone(a.getTelefone());
        return dto;
    }

    public Fornecedor toEntity(FornecedorDTO dto) {
        Fornecedor a = new Fornecedor();
        a.setId(dto.getId());
        a.setNome(dto.getNome());
        a.setCnpj(dto.getCnpj());
        a.setEmail(dto.getEmail());
        a.setEndereco(dto.getEndereco());
        a.setTelefone(dto.getTelefone());
        return a;
    }
}
