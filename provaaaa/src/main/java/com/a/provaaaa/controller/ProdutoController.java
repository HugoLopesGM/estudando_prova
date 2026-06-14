package com.a.provaaaa.controller;


import com.a.provaaaa.model.ProdutoDTOModel;
import com.a.provaaaa.model.ProdutoModel;
import com.a.provaaaa.service.ProdutoService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping(path = "/produtos")
public class ProdutoController {
    @Autowired
    private ProdutoService service;

    @PostMapping
    public ProdutoModel save(@Valid @RequestBody ProdutoModel produtoModel){
        return service.save(produtoModel);
    }

    @GetMapping
    public List<ProdutoModel>listarTodos(){
        return service.listarTodos();
    }

    @GetMapping("/{id}")
    public Optional<ProdutoModel>buscaPorId(@PathVariable UUID id){
        return service.buscaPorId(id);
    }

    @GetMapping("nome/{nome}")
    public List<ProdutoModel>buscaPorNome(@PathVariable String nome){
        return service.buscaPorNome(nome);
    }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable UUID id){
        service.deletar(id);
    }

    @PutMapping("/{id}")
    public ProdutoModel atualizar(@PathVariable UUID id, @RequestBody ProdutoModel produtoModel){
        produtoModel.setId(id);
        return service.save(produtoModel);
    }

}


