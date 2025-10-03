package com.bieldev.demo.controller;

import java.util.List;
//
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
//
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.bieldev.demo.model.Produto;
import com.bieldev.demo.service.ProdutoService;

//aqui é onde recebemos as requisições http
//ele é como o atendente da loja

@RestController // Marca nossa classe como rest (retorna um json)
@RequestMapping("/api/produtos") //define o endpoint
public class ProdutoController {
    @Autowired //Detecta que nosso controller precisa de service
    //e cria uma unica instancia de service(Singleton)
    private ProdutoService produtoService;

    @GetMapping // mapeia requisições http get
    public List<Produto> listarTodos(){
        return produtoService.listarProdutos();
    }
/*
     @GetMapping("/{id}")
    public Produto buscarPorId(@PathVariable Long id) {
        return produtoService.buscarPorId(id)
                             .orElse(null);
    }

       @GetMapping("/categoria")
    public List<Produto> buscarPorCategoria(@RequestParam String categoria) {
        return produtoService.buscarPorCategoria(categoria);
    }

    @PostMapping
public Produto cadastrarProduto(@RequestBody Produto produto) {
    return produtoService.cadastrarProduto(produto);
}

    */
}
