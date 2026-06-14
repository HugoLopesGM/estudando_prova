package com.a.provaaaa.service;

import com.a.provaaaa.model.ProdutoDTOModel;
import com.a.provaaaa.model.ProdutoModel;
import com.a.provaaaa.repository.ProdutoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class ProdutoService {
    @Autowired
    private ProdutoRepository repository;

    public ProdutoModel save(ProdutoModel produtoModel){
        return repository.save(produtoModel);
    }

    public List<ProdutoModel>listarTodos(){
        return repository.findAll();
    }

    public Optional<ProdutoModel>buscaPorId(UUID id){
        return repository.findById(id);
    }

    public List<ProdutoModel>buscaPorNome(String nome){
        return repository.findByNome(nome);
    }


    public void deletar(UUID id){
        repository.deleteById(id);
    }

    public ProdutoModel atualizar(UUID id, ProdutoModel produtoModel){
        produtoModel.setId(id);
        return repository.save(produtoModel);
    }


}
