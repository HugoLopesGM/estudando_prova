package com.a.provaaaa.service;

import com.a.provaaaa.model.ProdutoDTOModel;
import com.a.provaaaa.repository.ProdutoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProdutoDTOService {
@Autowired
private ProdutoRepository repository;
    public List<ProdutoDTOModel> listarDTO(){
        return repository.findAll()
                .stream()
                .map(produtoModel -> new ProdutoDTOModel(
                        produtoModel.getNome(),
                        produtoModel.getPreco()
                ))
                .toList();
    }

}
