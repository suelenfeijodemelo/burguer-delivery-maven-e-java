
package com.delivery.model;

public class Endereco {

    // Atributos
    private Long id;
    private Cliente cliente;
    private String cep;
    private String logradouro;
    private String numero;
    private String complemento;
    private String bairro;
    private String cidade;
    private String estado;

    // Construtor
    public Endereco(Cliente cliente, String cep,
                    String logradouro, String numero,
                    String complemento, String bairro,
                    String cidade, String estado) {

        if (cliente == null) {
            throw new IllegalArgumentException(
                "O cliente é obrigatório."
            );
        }

        if (cep == null || cep.isBlank()) {
            throw new IllegalArgumentException(
                "O CEP é obrigatório."
            );
        }

        if (logradouro == null || logradouro.isBlank()) {
            throw new IllegalArgumentException(
                "O logradouro é obrigatório."
            );
        }

        if (numero == null || numero.isBlank()) {
            throw new IllegalArgumentException(
                "O número é obrigatório."
            );
        }

        if (bairro == null || bairro.isBlank()) {
            throw new IllegalArgumentException(
                "O bairro é obrigatório."
            );
        }

        if (cidade == null || cidade.isBlank()) {
            throw new IllegalArgumentException(
                "A cidade é obrigatória."
            );
        }

        if (estado == null || estado.isBlank()) {
            throw new IllegalArgumentException(
                "O estado é obrigatório."
            );
        }

        this.cliente = cliente;
        this.cep = cep;
        this.logradouro = logradouro;
        this.numero = numero;
        this.complemento = complemento;
        this.bairro = bairro;
        this.cidade = cidade;
        this.estado = estado;
    }

    // Getters
    public Long getId() {
        return id;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public String getCep() {
        return cep;
    }

    public String getLogradouro() {
        return logradouro;
    }

    public String getNumero() {
        return numero;
    }

    public String getComplemento() {
        return complemento;
    }

    public String getBairro() {
        return bairro;
    }

    public String getCidade() {
        return cidade;
    }

    public String getEstado() {
        return estado;
    }

    // Definir ID
    public void setId(Long id) {

        if (id == null || id <= 0) {
            throw new IllegalArgumentException(
                "ID inválido."
            );
        }

        this.id = id;
    }

    // Exibir endereço
    public void exibirEndereco() {

        System.out.println("===== ENDEREÇO =====");
        System.out.println("CEP: " + cep);
        System.out.println("Logradouro: " + logradouro);
        System.out.println("Número: " + numero);
        System.out.println("Complemento: " + complemento);
        System.out.println("Bairro: " + bairro);
        System.out.println("Cidade: " + cidade);
        System.out.println("Estado: " + estado);
    }
}
	