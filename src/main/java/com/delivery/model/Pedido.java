
package com.delivery.model;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class Pedido {

    private Long id;
    private Cliente cliente;
    private List<ItemPedido> itens;
    private BigDecimal taxaEntrega;

    public Pedido(Cliente cliente) {

        if (cliente == null) {
            throw new IllegalArgumentException("O cliente é obrigatório.");
        }

        this.cliente = cliente;
        this.itens = new ArrayList<>();
        this.taxaEntrega = new BigDecimal("5.00");
    }

    public Long getId() {
        return id;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public List<ItemPedido> getItens() {
        return new ArrayList<>(itens);
    }

    public BigDecimal getTaxaEntrega() {
        return taxaEntrega;
    }
    
    public void setId(Long id) {
        if (id == null || id <= 0) {
            throw new IllegalArgumentException("ID do pedido inválido.");
        }

        this.id = id;
    }

    public void adicionarItem(Produto produto, int quantidade) {
        ItemPedido item = new ItemPedido(produto, quantidade);
        itens.add(item);
    }

    public BigDecimal calcularSubtotal() {
        BigDecimal subtotal = BigDecimal.ZERO;

        for (ItemPedido item : itens) {
            subtotal = subtotal.add(item.calcularSubtotal());
        }

        return subtotal;
    }

    public BigDecimal calcularTotal() {
        return calcularSubtotal().add(taxaEntrega);
    }

    public void exibirPedido() {

        System.out.println("\n===== RESUMO DO PEDIDO =====");

        System.out.println("Cliente: " + cliente.getNome());

        for (ItemPedido item : itens) {
            item.exibirItem();
        }

        System.out.println("Subtotal: R$ " + calcularSubtotal());
        System.out.println("Taxa de entrega: R$ " + taxaEntrega);
        System.out.println("Total: R$ " + calcularTotal());
    }
}
