package com.generation.ecommercejogos.model;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "tb_categoria")
public class Categoria {
@Id
@GeneratedValue( strategy = GenerationType.IDENTITY)
private Long id;

@NotBlank(message = "O Campo Produção deve ser preenchido obrigatoriamente!")
@Size(min = 1, max = 55, message = "O Campo Produção deve ter no mínimo 1 caracteres e no máximo 55!")
private String producao;

@NotBlank(message = "O Campo Gráficos deve ser preenchido obrigatoriamente!")
@Size(min = 2, max = 55, message = "O Campo Gráficos deve ter no mínimo 2 caracteres e no máximo 55!")
private String grafico;

@NotBlank(message = "O Campo Estilo deve ser preenchido obrigatoriamente!")
@Size(min = 3, max = 55, message = "O Campo Estilo deve ter no mínimo 3 caracteres e no máximo 55!")
private String estilo;

@NotBlank(message = "O Campo Jogabilidade deve ser preenchido obrigatoriamente!")
@Size(min = 2, max = 25, message = "O Campo Jogabilidade deve ter no mínimo 2 caracteres e no máximo 25!")
private String jogabilidade;

@NotBlank(message = "O Campo Desenvolvedor deve ser preenchido obrigatoriamente!")
@Size(min = 5, max = 55, message = "O Campo Desenvolvedor deve ter no mínimo 5 caracteres e no máximo 55!")
private String desenvolvedor;

@OneToMany(fetch = FetchType.LAZY, mappedBy = "categoria", cascade = CascadeType.REMOVE)
@JsonIgnoreProperties(value = "categoria", allowSetters = true)
private List<Produto> produto;

public Long getId() {
	return id;
}

public void setId(Long id) {
	this.id = id;
}

public String getProducao() {
	return producao;
}

public void setProducao(String producao) {
	this.producao = producao;
}

public String getGrafico() {
	return grafico;
}

public void setGrafico(String grafico) {
	this.grafico = grafico;
}

public String getEstilo() {
	return estilo;
}

public void setEstilo(String estilo) {
	this.estilo = estilo;
}

public String getJogabilidade() {
	return jogabilidade;
}

public void setJogabilidade(String jogabilidade) {
	this.jogabilidade = jogabilidade;
}

public String getDesenvolvedor() {
	return desenvolvedor;
}

public void setDesenvolvedor(String desenvolvedor) {
	this.desenvolvedor = desenvolvedor;
}

public List<Produto> getProduto() {
	return produto;
}

public void setProduto(List<Produto> produto) {
	this.produto = produto;
}

}
