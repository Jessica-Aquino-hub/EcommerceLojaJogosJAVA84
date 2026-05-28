package com.generation.ecommercejogos.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import com.generation.ecommercejogos.model.Categoria;
import com.generation.ecommercejogos.repository.CategoriaRepository;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/categoria")
@CrossOrigin(origins = "*", allowedHeaders = "*")
public class CategoriaController {
	@Autowired
	private CategoriaRepository categoriaRepository;

	@GetMapping
	public ResponseEntity<List<Categoria>> getAll() {
		return ResponseEntity.ok(categoriaRepository.findAll());
	}

	@GetMapping("producao/{producao}")
	public ResponseEntity<List<Categoria>> getByProducao(@PathVariable String producao) {
		return ResponseEntity.ok(categoriaRepository.findAllByProducaoContainingIgnoreCase(producao));
		
	}
	@GetMapping("grafico/{grafico}")
	public ResponseEntity<List<Categoria>> getByGrafico(@PathVariable String grafico) {
		return ResponseEntity.ok(categoriaRepository.findAllByGraficoContainingIgnoreCase(grafico));
	}
	
	@GetMapping("jogabilidade/{jogabilidade}")
	public ResponseEntity<List<Categoria>> getByJogabilidade(@PathVariable String jogabilidade) {
		return ResponseEntity.ok(categoriaRepository.findAllByJogabilidadeContainingIgnoreCase(jogabilidade));
	}
	
	@GetMapping("estilo/{estilo}")
	public ResponseEntity<List<Categoria>> getByEstilo(@PathVariable String estilo) {
		return ResponseEntity.ok(categoriaRepository.findAllByEstiloContainingIgnoreCase(estilo));
	}

	@GetMapping("desenvolvedor/{desenvolvedor}")
	public ResponseEntity<List<Categoria>> getByDesenvolvedor(@PathVariable String desenvolvedor) {
		return ResponseEntity.ok(categoriaRepository.findAllByDesenvolvedorContainingIgnoreCase(desenvolvedor));
	}
	
	@PostMapping
	public ResponseEntity<Categoria> post(@Valid @RequestBody Categoria categoria) {

		categoria.setId(null);

		return ResponseEntity.status(HttpStatus.CREATED)
				.body(categoriaRepository.save(categoria));
	}

	@PutMapping("/{id}")
	public ResponseEntity<Categoria> put(@Valid @RequestBody Categoria categoria) {
		return categoriaRepository.findById(categoria.getId())
				.map(resposta -> ResponseEntity.status(HttpStatus.CREATED).body(categoriaRepository.save(categoria)))
				.orElse(ResponseEntity.status(HttpStatus.NOT_FOUND).build());
	}

	@ResponseStatus(HttpStatus.NO_CONTENT)
	@DeleteMapping("/{id}")
	public void delete(@PathVariable Long id) {
		Optional<Categoria> categoria = categoriaRepository.findById(id);

		if (categoria.isEmpty())
			throw new ResponseStatusException(HttpStatus.NOT_FOUND);

		categoriaRepository.deleteById(id);
	}
}
