package com.generation.ecommercejogos.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
//trocar nome produto para jogo!!! depois ><
@Entity //cria a entidade/tabela
@Table(name = "tb_produto")
public class Produto {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
		
	@NotBlank(message = "O Nome do Jogo é obrigatório!")
	@Size(min = 5, max = 100, message = "O Nome do Jogo deve ter no minimo 5 e no máximo 100 caracteres.")
	private String titulo;
	
	@NotBlank(message = "O Tamanho do Jogo é obrigatório!")
	@Size(min = 2, max = 50, message = "O Tamanho do Jogo deve ter no minimo 10 e no máximo 1000 caracteres.")
	private String tamanho; // ver mais tarde qual seria a melhor opção
	
	@NotNull(message = "A disponibilidade do Jogo é obrigatório!")
	private boolean disponibilidade; 

	@ManyToOne
	@JsonIgnoreProperties("produto")
	private Categoria categoria;
	
	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getTitulo() {
		return titulo;
	}

	public void setTitulo(String titulo) {
		this.titulo = titulo;
	}

	public String getTamanho() {
		return tamanho;
	}

	public void setTamanho(String tamanho) {
		this.tamanho = tamanho;
	}

	public boolean isDisponibilidade() {
		return disponibilidade;
	}

	public void setDisponibilidade(boolean disponibilidade) {
		this.disponibilidade = disponibilidade;
	}

	public Categoria getCategoria() {
		return categoria;
	}

	public void setCategoria(Categoria categoria) {
		this.categoria = categoria;
	}

	
}

