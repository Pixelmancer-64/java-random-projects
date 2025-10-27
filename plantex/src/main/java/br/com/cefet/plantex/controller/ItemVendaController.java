package br.com.cefet.plantex.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.cefet.plantex.dto.ItemVendaDTO;
import br.com.cefet.plantex.service.ItemVendaService;
import io.swagger.v3.oas.annotations.tags.Tag;

@Tag(name = "Itens venda", description = "Gerenciamento de Itens de venda, usados para registrar vendas")
@RestController
@RequestMapping("/itensvenda")
public class ItemVendaController {

    @Autowired
    private ItemVendaService service;

    @GetMapping
    public List<ItemVendaDTO> findAll() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<ItemVendaDTO> findById(@PathVariable Integer id) {
        try {
            return ResponseEntity.ok(service.findById(id));
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping
    public ResponseEntity<ItemVendaDTO> create(@RequestBody ItemVendaDTO dto) {
        return ResponseEntity.ok(service.save(dto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ItemVendaDTO> update(@PathVariable Integer id, @RequestBody ItemVendaDTO dto){
        try{
            return ResponseEntity.ok(service.update(id, dto));
        } catch(Exception e){
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        if (service.delete(id)) {
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}
