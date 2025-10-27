package br.com.cefet.plantex.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.com.cefet.plantex.dto.ItemVendaDTO;
import br.com.cefet.plantex.model.ItemVenda;
import br.com.cefet.plantex.model.Produto;
import br.com.cefet.plantex.model.Venda;
import br.com.cefet.plantex.repository.ItemVendaRepository;
import br.com.cefet.plantex.repository.ProdutoRepository;
import br.com.cefet.plantex.repository.VendaRepository;
import jakarta.persistence.EntityNotFoundException;

@Service
public class ItemVendaService {

    @Autowired
    private ItemVendaRepository itemVendaRepository;

    @Autowired
    private ProdutoRepository produtoRepository;

    @Autowired
    private VendaRepository vendaRepository;

    public List<ItemVendaDTO> findAll() {
        return itemVendaRepository.findAll()
                .stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    public ItemVendaDTO findById(Integer id) {
        return itemVendaRepository.findById(id)
                .map(this::toDTO)
                .orElseThrow(() -> new EntityNotFoundException("ItemVenda não encontrada"));
    }

    public ItemVendaDTO save(ItemVendaDTO dto) {
        ItemVenda entidade = toEntity(dto);
        return toDTO(itemVendaRepository.save(entidade));
    }

    public ItemVendaDTO update(Integer id, ItemVendaDTO dto) {
        ItemVenda existente = itemVendaRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("ItemVenda não encontrada"));

        existente.setQuantidade(dto.getQuantidade());
        existente.setValorPago(dto.getValorPago());

        if (dto.getProdutoDTO() != null) {
            Produto produto = produtoRepository.findById(dto.getProdutoDTO().getId())
                    .orElseThrow(() -> new EntityNotFoundException("Produto não encontrado"));
            existente.setProduto(produto);
        }

        if (dto.getVenda() != null) {
            Venda venda = vendaRepository.findById(dto.getVenda().getId())
                    .orElseThrow(() -> new EntityNotFoundException("Venda não encontrada"));
            existente.setVenda(venda);
        }

        return toDTO(itemVendaRepository.save(existente));
    }

    public boolean delete(Integer id) {
        ItemVenda itemVenda = itemVendaRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("ItemVenda não encontrada"));
        itemVendaRepository.delete(itemVenda);
        return true;
    }

    public ItemVendaDTO toDTO(ItemVenda entity) {
        ItemVendaDTO dto = new ItemVendaDTO();
        dto.setId(entity.getId());
        dto.setQuantidade(entity.getQuantidade());
        dto.setValorPago(entity.getValorPago());

        if (entity.getProduto() != null) {
            dto.setProdutoDTO(new ProdutoService().toDTO(entity.getProduto()));
        }

        if (entity.getVenda() != null) {
            dto.setVenda(new VendaService().toDTO(entity.getVenda()));
        }

        return dto;
    }

    public ItemVenda toEntity(ItemVendaDTO dto) {
        ItemVenda entity = new ItemVenda();
        entity.setId(dto.getId());
        entity.setQuantidade(dto.getQuantidade());
        entity.setValorPago(dto.getValorPago());

        if (dto.getProdutoDTO() != null) {
            Produto produto = produtoRepository.findById(dto.getProdutoDTO().getId())
                    .orElseThrow(() -> new EntityNotFoundException("Produto não encontrado"));
            entity.setProduto(produto);
        }

        if (dto.getVenda() != null) {
            Venda venda = vendaRepository.findById(dto.getVenda().getId())
                    .orElseThrow(() -> new EntityNotFoundException("Venda não encontrada"));
            entity.setVenda(venda);
        }

        return entity;
    }
}
