package br.com.cefet.plantex.service;


import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.com.cefet.plantex.dto.CategoriaDTO;
import br.com.cefet.plantex.model.Categoria;
import br.com.cefet.plantex.repository.CategoriaRepository;
import jakarta.persistence.EntityNotFoundException;

@Service
public class CategoriaService {
    
    @Autowired
    private CategoriaRepository repository;

    
    public List<CategoriaDTO> findAll() {
        return repository.findAll()
                .stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    public CategoriaDTO findById(Integer id) {
        return repository.findById(id)
                .map(this::toDTO)
                .orElseThrow(() -> new EntityNotFoundException("Categoria não encontrada"));
    }

    public CategoriaDTO save(CategoriaDTO dto) {
        Categoria entidade = toEntity(dto);
        return toDTO(repository.save(entidade));
    }

    public CategoriaDTO update(Integer id, CategoriaDTO dto) {
        Categoria existente = repository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Categoria não encontrada"));

        existente.setNome(dto.getNome());
        existente.setDescricao(dto.getDescricao());

        return toDTO(repository.save(existente));
    }

    public boolean delete(Integer id) {
        Categoria Categoria = repository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Categoria não encontrada"));
        repository.delete(Categoria);
        return true;
    }

    public CategoriaDTO toDTO(Categoria a) {
        CategoriaDTO dto = new CategoriaDTO();
        if (a.getId() != null) {
            dto.setId(a.getId());
        }
        dto.setNome(a.getNome());
        dto.setDescricao(a.getDescricao());
        return dto;
    }

    public Categoria toEntity(CategoriaDTO dto) {
        Categoria a = new Categoria();
        a.setId(dto.getId());
        a.setNome(dto.getNome());
        a.setDescricao(dto.getDescricao());
        return a;
    }
}
