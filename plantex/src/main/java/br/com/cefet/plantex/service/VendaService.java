package br.com.cefet.plantex.service;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.com.cefet.plantex.dto.ItemVendaDTO;
import br.com.cefet.plantex.dto.ProdutoDTO;
import br.com.cefet.plantex.dto.VendaDTO;
import br.com.cefet.plantex.model.ItemVenda;
import br.com.cefet.plantex.model.Produto;
import br.com.cefet.plantex.model.Venda;
import br.com.cefet.plantex.repository.VendaRepository;
import jakarta.persistence.EntityNotFoundException;

@Service
public class VendaService {

    @Autowired
    private VendaRepository vendaRepository;

    // --- CRUD Operations ---

    public List<VendaDTO> findAll() {
        return vendaRepository.findAll()
                .stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    public VendaDTO findById(Integer id) {
        Venda venda = vendaRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Venda não encontrada"));
        return toDTO(venda);
    }

    public VendaDTO save(VendaDTO dto) {
        Venda venda = toEntity(dto);
        venda = vendaRepository.save(venda);
        return toDTO(venda);
    }

    public VendaDTO update(Integer id, VendaDTO dto) {
        Venda vendaExistente = vendaRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Venda não encontrada"));

        vendaExistente.setData(dto.getData());
        vendaExistente.setDesconto(dto.getDesconto());

        // Clear and replace itensVenda
        vendaExistente.getItensVenda().clear();

        List<ItemVenda> itens = dto.getItensVenda() == null ? List.of()
                : Arrays.stream(dto.getItensVenda())
                        .map(this::toItemVendaEntity)
                        .collect(Collectors.toList());

        itens.forEach(item -> item.setVenda(vendaExistente));
        vendaExistente.getItensVenda().addAll(itens);

        return toDTO(vendaRepository.save(vendaExistente));
    }

    public boolean delete(Integer id) {
        Venda venda = vendaRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Venda não encontrada"));
        vendaRepository.delete(venda);
        return true;
    }

    // --- Conversion Methods ---

    public VendaDTO toDTO(Venda venda) {
        VendaDTO dto = new VendaDTO();
        dto.setId(venda.getId());
        dto.setData(venda.getData());
        dto.setDesconto(venda.getDesconto());

        ItemVendaDTO[] itensDTO = venda.getItensVenda()
                .stream()
                .map(this::toItemVendaDTO)
                .toArray(ItemVendaDTO[]::new);
        dto.setItensVenda(itensDTO);

        return dto;
    }

    private ItemVendaDTO toItemVendaDTO(ItemVenda item) {
        ItemVendaDTO dto = new ItemVendaDTO();
        dto.setId(item.getId());
        dto.setQuantidade(item.getQuantidade());
        dto.setValorPago(item.getValorPago());

        Produto produto = item.getProduto();
        if (produto != null) {
            ProdutoDTO produtoDTO = new ProdutoDTO();
            produtoDTO.setId(produto.getId());
            produtoDTO.setDescricao(produto.getDescricao());
            produtoDTO.setPreco(produto.getPreco());
            produtoDTO.setCusto(produto.getCusto());
            produtoDTO.setEstoque(produto.getEstoque());

            // Optional: map CategoriaDTO and FornecedorDTO here if needed

            dto.setProdutoDTO(produtoDTO);
        }

        return dto;
    }

    private Venda toEntity(VendaDTO dto) {
        if (dto == null)
            return null;

        Venda venda = new Venda();
        venda.setId(dto.getId());
        venda.setData(dto.getData());
        venda.setDesconto(dto.getDesconto());

        List<ItemVenda> itens = dto.getItensVenda() == null ? List.of()
                : Arrays.stream(dto.getItensVenda())
                        .map(this::toItemVendaEntity)
                        .collect(Collectors.toList());

        itens.forEach(item -> item.setVenda(venda));
        venda.setItensVenda(itens);

        return venda;
    }

    private ItemVenda toItemVendaEntity(ItemVendaDTO dto) {
        if (dto == null)
            return null;

        ItemVenda item = new ItemVenda();
        item.setId(dto.getId());
        item.setQuantidade(dto.getQuantidade());
        item.setValorPago(dto.getValorPago());

        if (dto.getProdutoDTO() != null) {
            Produto produto = new Produto();
            produto.setId(dto.getProdutoDTO().getId());
            // Optional: populate full Produto entity if necessary
            item.setProduto(produto);
        }

        return item;
    }
}
