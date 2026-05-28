package com.generation.ecommercejogos.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.generation.ecommercejogos.model.Categoria;

public interface CategoriaRepository extends JpaRepository<Categoria, Long> {
	public List<Categoria> findAllByProducaoContainingIgnoreCase(String producao);

	public List<Categoria> findAllByGraficoContainingIgnoreCase(String grafico);

	public List<Categoria> findAllByJogabilidadeContainingIgnoreCase(String jogabilidade);

	public List<Categoria> findAllByEstiloContainingIgnoreCase(String estilo);

	public List<Categoria> findAllByDesenvolvedorContainingIgnoreCase(String desenvolvedor);

}
