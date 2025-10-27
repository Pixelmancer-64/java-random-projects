package br.com.cefet.plantex.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.com.cefet.plantex.dto.CategoriaDTO;
import br.com.cefet.plantex.dto.FornecedorDTO;
import br.com.cefet.plantex.dto.ProdutoDTO;
import br.com.cefet.plantex.model.Categoria;
import br.com.cefet.plantex.model.Fornecedor;
import br.com.cefet.plantex.model.Produto;
import br.com.cefet.plantex.repository.CategoriaRepository;
import br.com.cefet.plantex.repository.FornecedorRepository;
import br.com.cefet.plantex.repository.ProdutoRepository;
import jakarta.persistence.EntityNotFoundException;

@Service
public class ProdutoService {

    @Autowired
    private ProdutoRepository produtoRepository;

    @Autowired
    private CategoriaRepository categoriaRepository;

    @Autowired
    private FornecedorRepository fornecedorRepository;

    public List<ProdutoDTO> findAll() {
        return produtoRepository.findAll()
                .stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    public ProdutoDTO findById(Integer id) {
        Produto produto = produtoRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Produto não encontrado"));
        return toDTO(produto);
    }

    public ProdutoDTO save(ProdutoDTO dto) {
        Produto produto = toEntity(dto);
        produto = produtoRepository.save(produto);
        return toDTO(produto);
    }

    public ProdutoDTO update(Integer id, ProdutoDTO dto) {
        Produto produtoExistente = produtoRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Produto não encontrado"));

        produtoExistente.setDescricao(dto.getDescricao());
        produtoExistente.setNome(dto.getNome());

        produtoExistente.setPreco(dto.getPreco());
        produtoExistente.setCusto(dto.getCusto());
        produtoExistente.setEstoque(dto.getEstoque());

        Categoria categoria = categoriaRepository.findById(dto.getCategoria().getId())
                .orElseThrow(() -> new EntityNotFoundException("Categoria não encontrada"));
        produtoExistente.setCategoria(categoria);

        Fornecedor fornecedor = fornecedorRepository.findById(dto.getFornecedor().getId())
                .orElseThrow(() -> new EntityNotFoundException("Fornecedor não encontrado"));
        produtoExistente.setFornecedor(fornecedor);

        return toDTO(produtoRepository.save(produtoExistente));
    }

    public boolean delete(Integer id) {
        Produto produto = produtoRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Produto não encontrado"));
        produtoRepository.delete(produto);
        return true;
    }

    public ProdutoDTO toDTO(Produto produto) {
        ProdutoDTO dto = new ProdutoDTO();
        dto.setId(produto.getId());
        dto.setNome(produto.getNome());
        dto.setDescricao(produto.getDescricao());
        dto.setCusto(produto.getCusto());
        dto.setPreco(produto.getPreco());
        dto.setEstoque(produto.getEstoque());

        Categoria categoria = produto.getCategoria();
        Fornecedor fornecedor = produto.getFornecedor();

        if (categoria != null) {
            dto.setCategoria(new CategoriaDTO(categoria.getId(), categoria.getNome(), categoria.getDescricao()));
        }

        if (fornecedor != null) {
            dto.setFornecedor(new FornecedorDTO(fornecedor.getId(), fornecedor.getNome(), fornecedor.getCnpj(),
                    fornecedor.getEndereco(), fornecedor.getEmail(), fornecedor.getTelefone()));
        }

        return dto;
    }

    public Produto toEntity(ProdutoDTO dto) {
        Produto produto = new Produto();

        if (dto.getId() != null && dto.getId() > 0) {
            produto.setId(dto.getId());
        }

        produto.setDescricao(dto.getDescricao());
        produto.setNome(dto.getNome());
        produto.setCusto(dto.getCusto());
        produto.setPreco(dto.getPreco());
        produto.setEstoque(dto.getEstoque());

        if (dto.getCategoria() != null) {
            Categoria categoria = categoriaRepository.findById(dto.getCategoria().getId())
                    .orElseThrow(() -> new EntityNotFoundException("Categoria não encontrada"));
            produto.setCategoria(categoria);
        }

        if (dto.getFornecedor() != null) {
            Fornecedor fornecedor = fornecedorRepository.findById(dto.getFornecedor().getId())
                    .orElseThrow(() -> new EntityNotFoundException("Fornecedor não encontrado"));
            produto.setFornecedor(fornecedor);
        }

        return produto;
    }

}