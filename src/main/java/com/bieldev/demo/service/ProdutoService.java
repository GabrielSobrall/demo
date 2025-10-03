package com.bieldev.demo.service;
//
import java.util.*;
//
import org.springframework.stereotype.Service;

import com.bieldev.demo.model.Produto;

//Aqui fica nossa logica - cerebro da nossa api
//pense nele como gerente da loja

@Service// marca nossa classe como componente
//de serviço (camada de negocios)
public class ProdutoService{
    private List<Produto> bancoDeDados = new ArrayList<>();

    public ProdutoService(){
        bancoDeDados.add(new Produto(1L, "Notebook", 45.00, 4.00, "Eletro"));
    }

    //lista nossos produtos

    public List<Produto> listarProdutos(){
        return new ArrayList<>(bancoDeDados);

    }

    /* 
    public Optional<Produto> buscarPorId(Long id) {
        return bancoDeDados.stream()
                           .filter(produto -> produto.getId().equals(id))
                           .findFirst();
    }

    public List<Produto> buscarPorCategoria(String categoria) {
    return bancoDeDados.stream()
                       .filter(produto -> produto.getCategoria().equalsIgnoreCase(categoria))
                       .toList();
}

public Produto cadastrarProduto(Produto produto) {
    // Você pode gerar o id automaticamente, se quiser:
    long novoId = bancoDeDados.stream()
                              .mapToLong(Produto::getId)
                              .max()
                              .orElse(0L) + 1;
    produto.setId(novoId);
    
    bancoDeDados.add(produto);
    return produto;
}
*/

}