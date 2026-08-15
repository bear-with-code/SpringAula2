package com.example.springloja.controller;

import com.example.springloja.entities.Produto;
import com.example.springloja.services.ProdutoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/produtos")
public class ProdutoController {
    @Autowired
    private ProdutoService service;

    @GetMapping
    public List<Produto> listar() {
        return service.listarTodos();
    }

    @PostMapping
    public String criar(@RequestBody Produto produto) {
        service.salvar(produto);
        return "Produto " + produto.getNome() + " criado com sucesso!";
    }

    @PatchMapping("/{id}")
    public String update(@PathVariable Long id, @RequestBody Produto produto){
        produto.setId(id);
        service.atualizar(produto);
        return "Produto atualizado com sucesso!";
    }

    @PutMapping("/{id}")
    public String atualizar(@PathVariable Long id, @RequestBody Produto produto){
        produto.setId(id);
        service.atualizar(produto);
        return "Produto atualizado com sucesso!";
    }

    @DeleteMapping("/{id}")
    public String deletar(@PathVariable Long id){
        service.excluir(id);
        return "Produto deletado com sucesso!";
    }

    @DeleteMapping
    public String limpar(){
        service.deleteAll();
        return "Lista de Produtos deletados com sucesso!";
    }

    @GetMapping("/filtro-nome")
    public List<Produto> filtrarPorNome(@RequestParam String nome){
        return service.buscarPorNome(nome);
    }

    @GetMapping("/filtro-preco")
    public List<Produto> filtrarPorPreco(@RequestParam(name = "valor") Double preco){
        return service.buscarPorPrecoMaximo(preco);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Produto> buscarPorId(@PathVariable Long id){
        Produto obj = service.buscarPorId(id);

        if(obj != null){
            return ResponseEntity.ok(obj);
        }
        else {
            return ResponseEntity.notFound().build();
        }
    }
}
