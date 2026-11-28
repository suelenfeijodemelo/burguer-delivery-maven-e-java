
package com.delivery.dao;

import com.delivery.config.DatabaseConnection;
import com.delivery.model.Cliente;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class ClienteDAO {

    // Cadastrar cliente
    public void cadastrar(Cliente cliente) throws SQLException {

        String sql = """
            INSERT INTO clientes (nome, telefone, email)
            VALUES (?, ?, ?)
            """;

        try (Connection conexao = DatabaseConnection.conectar();
             PreparedStatement comando =
                 conexao.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            comando.setString(1, cliente.getNome());
            comando.setString(2, cliente.getTelefone());
            comando.setString(3, cliente.getEmail());

            comando.executeUpdate();

            try (ResultSet resultado = comando.getGeneratedKeys()) {
                if (resultado.next()) {
                    cliente.setId(resultado.getLong(1));
                }
            }
        }
    }

    // Listar todos os clientes
    public List<Cliente> listarTodos() throws SQLException {

        List<Cliente> clientes = new ArrayList<>();

        String sql = """
            SELECT id, nome, telefone, email, ativo
            FROM clientes
            ORDER BY id
            """;

        try (Connection conexao = DatabaseConnection.conectar();
             PreparedStatement comando = conexao.prepareStatement(sql);
             ResultSet resultado = comando.executeQuery()) {

            while (resultado.next()) {

                Cliente cliente = new Cliente(
                    resultado.getString("nome"),
                    resultado.getString("telefone"),
                    resultado.getString("email")
                );

                cliente.setId(resultado.getLong("id"));
                cliente.setAtivo(resultado.getBoolean("ativo"));

                clientes.add(cliente);
            }
        }

        return clientes;
    }
}
	