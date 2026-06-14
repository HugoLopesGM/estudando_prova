package com.a.provaaaa.controller;

import com.a.provaaaa.model.ProdutoDTOModel;
import com.a.provaaaa.service.ProdutoDTOService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class ProdutoDTOController {
    @Autowired
    private ProdutoDTOService service;
    @GetMapping("/dto")
    public List<ProdutoDTOModel> listarDTO(){
        return service.listarDTO();
    }
}
