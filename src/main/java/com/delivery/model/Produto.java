
package com.delivery.model;

import java.math.BigDecimal;

public class Produto {

    // Atributos
	private Long id;
    private String nome;
    private String descricao;
    private BigDecimal preco;
    private String categoria;
    private boolean disponivel;

    // Construtor
    public Produto(String nome, String descricao,
                   BigDecimal preco, String categoria) {
//is blank = seé nulo
        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException(
                "O nome do produto é obrigatório."
            );
        }

        if (descricao == null || descricao.isBlank()) {
            throw new IllegalArgumentException(
                "A descrição é obrigatória."
            );
        }

        if (preco == null || preco.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException(
                "O preço não pode ser nulo ou negativo."
            );
        }

        if (categoria == null || categoria.isBlank()) {
            throw new IllegalArgumentException(
                "A categoria é obrigatória."
            );
        }

        this.nome = nome;
        this.descricao = descricao;
        this.preco = preco;
        this.categoria = categoria;
        this.disponivel = true;
    }

    // Getters
    public String getNome() {
        return nome;
    }

    public String getDescricao() {
        return descricao;
    }

    public BigDecimal getPreco() {
        return preco;
    }

    public String getCategoria() {
        return categoria;
    }

    public boolean isDisponivel() {
        return disponivel;
    }

    public Long getId() {
        return id;
    }

   
    // Atualizar preço
    public void atualizarPreco(BigDecimal novoPreco) {

        if (novoPreco == null ||
            novoPreco.compareTo(BigDecimal.ZERO) < 0) {

            throw new IllegalArgumentException(
                "O novo preço não pode ser nulo ou negativo."
            );
        }

        this.preco = novoPreco;
    }

    // Atualizar disponibilidade
    public void setDisponivel(boolean disponivel) {
        this.disponivel = disponivel;
    }
    public void setId(Long id) {
        if (id == null || id <= 0) {
            throw new IllegalArgumentException("ID inválido.");
        }

        this.id = id;
    }
    // Consultar disponibilidade
    public void consultarDisponibilidade() {

        if (disponivel) {
            System.out.println("Produto disponível");
        } else {
            System.out.println("Produto indisponível");
        }
    }

    // Exibir produto
    public void exibirProduto() {

        System.out.println("Produto: " + nome);
        System.out.println("Descrição: " + descricao);
        System.out.println("Preço: R$ " + preco);
        System.out.println("Categoria: " + categoria);
        System.out.println("Disponibilidade: " +
            (disponivel ? "Disponível" : "Indisponível"));
    }
}

