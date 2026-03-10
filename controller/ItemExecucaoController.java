package com.gerenciamentoTarefas.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.gerenciamentoTarefas.entity.ItemExecucao;
import com.gerenciamentoTarefas.service.ItemExecucaoService;




@RestController
@RequestMapping("/itemExecucao")
public class ItemExecucaoController {
	@Autowired
    private ItemExecucaoService itemExecucaoService;

    public ItemExecucaoController(ItemExecucaoService itemExecucaoService) {
        this.itemExecucaoService = itemExecucaoService;
    }
    
    
    @GetMapping("/{id}")
    public ResponseEntity<ItemExecucao> buscarItemExecucaoId(@PathVariable Long id) {
    	ItemExecucao itemExecucao = itemExecucaoService.buscarItemExecucaoPorId(id);
        if (itemExecucao != null) {
            return ResponseEntity.ok(itemExecucao);
        } else {
            return ResponseEntity.notFound().build();
        }
    }
    
    @GetMapping("/")
    public ResponseEntity<List<ItemExecucao>> buscarTodosItemExecucao() {
        List<ItemExecucao> itemExecucao = itemExecucaoService.buscarTodosItemExecucao();
        return ResponseEntity.ok(itemExecucao);
    }

 
    @PostMapping("/")
    public ResponseEntity<ItemExecucao> salvaItemExecucao(@RequestBody ItemExecucao itemExecucao) {
        ItemExecucao saveItemExecucao = itemExecucaoService.salvarItemExecucao(itemExecucao);
        return ResponseEntity.status(HttpStatus.CREATED).body(saveItemExecucao);
    }
    
 
    @PutMapping("/{id}")
    public ResponseEntity<ItemExecucao> alteraItemExecucao(@PathVariable Long id, @RequestBody ItemExecucao itemExecucao) {
        ItemExecucao atualizaItemExecucao= itemExecucaoService.atualizarItemExecucao(id, itemExecucao);
        if (atualizaItemExecucao!= null) {
            return ResponseEntity.ok(atualizaItemExecucao); // Retorna o produto atualizado
        } else {
            return ResponseEntity.notFound().build(); // Retorna 404 se o produto não for encontrado
        }
    }
    
 
    @DeleteMapping("/{id}")
    public ResponseEntity<ItemExecucaoController> apagaItemExecucao(@PathVariable Long id) {
        boolean apagaItemExecucao= itemExecucaoService.apagarItemExecucao(id);
        if (apagaItemExecucao) {
            return ResponseEntity.status(HttpStatus.NO_CONTENT).build(); // Retorna 204 No Content
        } else {
            return ResponseEntity.notFound().build(); // Retorna 404 se o produto não for encontrado
        }
    }
}
