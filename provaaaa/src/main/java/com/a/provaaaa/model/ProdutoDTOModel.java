package com.a.provaaaa.model;

import jakarta.persistence.Entity;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor

public class ProdutoDTOModel {
    private String nome;
    private double preco;

    public ProdutoDTOModel(ProdutoModel produtoModel){
        this.nome=produtoModel.getNome();
        this.preco=produtoModel.getPreco();
    }
}
