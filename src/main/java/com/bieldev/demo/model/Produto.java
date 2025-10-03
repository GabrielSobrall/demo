package com.bieldev.demo.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data //cria automaticamente os get,set, tostring
@AllArgsConstructor //cria auto todos os contrutores
@NoArgsConstructor // cria os contrutores vazios
public class Produto {

    private Long id;
    private String nome;
    private Double preco;
    private Double estoque;
    private String categoria;
    
    
}
