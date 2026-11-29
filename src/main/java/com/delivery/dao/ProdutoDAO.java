
package com.delivery.dao;

import com.delivery.config.DatabaseConnection;
import com.delivery.model.Produto;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class ProdutoDAO {

    // =====================================
    // CADASTRAR PRODUTO
    // =====================================

    public void cadastrar(Produto produto) throws SQLException {

        String sql = """
            INSERT INTO produtos
            (nome, descricao, preco, categoria, disponivel)
            VALUES (?, ?, ?, ?, ?)
            """;

        try (Connection conexao = DatabaseConnection.conectar();
             PreparedStatement comando = conexao.prepareStatement(
                 sql, Statement.RETURN_GENERATED_KEYS)) {

            comando.setString(1, produto.getNome());
            comando.setString(2, produto.getDescricao());
            comando.setBigDecimal(3, produto.getPreco());
            comando.setString(4, produto.getCategoria());
            comando.setBoolean(5, produto.isDisponivel());

            comando.executeUpdate();

            try (ResultSet resultado = comando.getGeneratedKeys()) {
                if (resultado.next()) {
                    produto.setId(resultado.getLong(1));
                }
            }
        }
    }

    // =====================================
    // LISTAR TODOS OS PRODUTOS
    // =====================================

    public List<Produto> listarTodos() throws SQLException {

        List<Produto> produtos = new ArrayList<>();

        String sql = """
            SELECT id, nome, descricao, preco, categoria, disponivel
            FROM produtos
            ORDER BY id
            """;

        try (Connection conexao = DatabaseConnection.conectar();
             PreparedStatement comando = conexao.prepareStatement(sql);
             ResultSet resultado = comando.executeQuery()) {

            while (resultado.next()) {

                Produto produto = mapearProduto(resultado);

                produtos.add(produto);
            }
        }

        return produtos;
    }

    // =====================================
    // BUSCAR PRODUTO POR ID
    // =====================================

    public Produto buscarPorId(Long id) throws SQLException {

        String sql = """
            SELECT id, nome, descricao, preco, categoria, disponivel
            FROM produtos
            WHERE id = ?
            """;

        try (Connection conexao = DatabaseConnection.conectar();
             PreparedStatement comando = conexao.prepareStatement(sql)) {

            comando.setLong(1, id);

            try (ResultSet resultado = comando.executeQuery()) {

                if (resultado.next()) {
                    return mapearProduto(resultado);
                }
            }
        }

        return null;
    }

    // =====================================
    // ATUALIZAR PREÇO
    // =====================================

    public boolean atualizarPreco(Long id, java.math.BigDecimal novoPreco)
            throws SQLException {

        String sql = """
            UPDATE produtos
            SET preco = ?
            WHERE id = ?
            """;

        try (Connection conexao = DatabaseConnection.conectar();
             PreparedStatement comando = conexao.prepareStatement(sql)) {

            comando.setBigDecimal(1, novoPreco);
            comando.setLong(2, id);

            return comando.executeUpdate() > 0;
        }
    }

    // =====================================
    // ALTERAR DISPONIBILIDADE
    // =====================================

    public boolean atualizarDisponibilidade(Long id, boolean disponivel)
            throws SQLException {

        String sql = """
            UPDATE produtos
            SET disponivel = ?
            WHERE id = ?
            """;

        try (Connection conexao = DatabaseConnection.conectar();
             PreparedStatement comando = conexao.prepareStatement(sql)) {

            comando.setBoolean(1, disponivel);
            comando.setLong(2, id);

            return comando.executeUpdate() > 0;
        }
    }

    // =====================================
    // MAPEAR RESULTADO PARA OBJETO JAVA
    // =====================================

    private Produto mapearProduto(ResultSet resultado) throws SQLException {

        Produto produto = new Produto(
            resultado.getString("nome"),
            resultado.getString("descricao"),
            resultado.getBigDecimal("preco"),
            resultado.getString("categoria")
        );

        produto.setId(resultado.getLong("id"));
        produto.setDisponivel(resultado.getBoolean("disponivel"));

        return produto;
    }
}
