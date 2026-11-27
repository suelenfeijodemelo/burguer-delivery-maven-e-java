
package com.delivery.model;

public class Cliente {

    // Atributos
    private Long id;
    private String nome;
    private String telefone;
    private String email;
    private boolean ativo;

    // Construtor
    public Cliente(String nome, String telefone, String email) {

        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException(
                "O nome do cliente é obrigatório."
            );
        }

        if (telefone == null || telefone.isBlank()) {
            throw new IllegalArgumentException(
                "O telefone é obrigatório."
            );
        }

        this.nome = nome;
        this.telefone = telefone;
        this.email = email;
        this.ativo = true;
    }

    // Getters
    public Long getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public String getTelefone() {
        return telefone;
    }

    public String getEmail() {
        return email;
    }

    public boolean isAtivo() {
        return ativo;
    }

    // Definir ID após cadastro no banco
    public void setId(Long id) {

        if (id == null || id <= 0) {
            throw new IllegalArgumentException(
                "ID inválido."
            );
        }

        this.id = id;
    }

    // Atualizar dados
    public void atualizarDados(String nome, String telefone,
                               String email) {

        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException(
                "O nome é obrigatório."
            );
        }

        if (telefone == null || telefone.isBlank()) {
            throw new IllegalArgumentException(
                "O telefone é obrigatório."
            );
        }

        this.nome = nome;
        this.telefone = telefone;
        this.email = email;
    }

    // Ativar ou desativar cadastro
    public void setAtivo(boolean ativo) {
        this.ativo = ativo;
    }

    // Exibir cliente
    public void exibirCliente() {

        System.out.println("===== DADOS DO CLIENTE =====");
        System.out.println("ID: " + id);
        System.out.println("Nome: " + nome);
        System.out.println("Telefone: " + telefone);
        System.out.println("E-mail: " + email);
        System.out.println("Ativo: " + (ativo ? "Sim" : "Não"));
    }
}
