
package com.delivery.model;

import java.math.BigDecimal;

public class ItemPedido {

    private Produto produto;
    private int quantidade;

    public ItemPedido(Produto produto, int quantidade) {

        if (produto == null) {
            throw new IllegalArgumentException("O produto é obrigatório.");
        }

        if (quantidade <= 0) {
            throw new IllegalArgumentException("A quantidade deve ser maior que zero.");
        }

        if (!produto.isDisponivel()) {
            throw new IllegalArgumentException("O produto está indisponível.");
        }

        this.produto = produto;
        this.quantidade = quantidade;
    }

    public Produto getProduto() {
        return produto;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public BigDecimal calcularSubtotal() {
        return produto.getPreco().multiply(
            BigDecimal.valueOf(quantidade)
        );
    }

    public void exibirItem() {
        System.out.println("Produto: " + produto.getNome());
        System.out.println("Quantidade: " + quantidade);
        System.out.println("Subtotal: R$ " + calcularSubtotal());
    }
}
