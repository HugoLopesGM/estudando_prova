package com.a.provaaaa.repository;

import com.a.provaaaa.model.ProdutoModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface ProdutoRepository extends JpaRepository<ProdutoModel, UUID> {
    List<ProdutoModel>findByNome(String nome);
}
