package com.generation.ecommercejogos.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.generation.ecommercejogos.model.Produto;

public interface ProdutoRepository extends JpaRepository<Produto, Long> {
	List<Produto> findAllByTituloContainingIgnoreCase(String titulo);
}
