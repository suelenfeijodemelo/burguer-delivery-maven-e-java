
package com.delivery.dao;

import com.delivery.config.DatabaseConnection;
import com.delivery.model.Endereco;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class EnderecoDAO {

    // Cadastrar endereço
    public void cadastrar(Endereco endereco) throws SQLException {

        String sql = """
            INSERT INTO enderecos
            (cliente_id, cep, logradouro, numero, complemento,
             bairro, cidade, estado)
            VALUES (?, ?, ?, ?, ?, ?, ?, ?)
            """;

        try (Connection conexao = DatabaseConnection.conectar();
             PreparedStatement comando = conexao.prepareStatement(
                 sql, Statement.RETURN_GENERATED_KEYS)) {

            comando.setLong(1, endereco.getCliente().getId());
            comando.setString(2, endereco.getCep());
            comando.setString(3, endereco.getLogradouro());
            comando.setString(4, endereco.getNumero());
            comando.setString(5, endereco.getComplemento());
            comando.setString(6, endereco.getBairro());
            comando.setString(7, endereco.getCidade());
            comando.setString(8, endereco.getEstado());

            comando.executeUpdate();

            try (ResultSet resultado = comando.getGeneratedKeys()) {
                if (resultado.next()) {
                    endereco.setId(resultado.getLong(1));
                }
            }
        }
    }

    // Listar todos os endereços
    public List<Endereco> listarTodos() throws SQLException {

        List<Endereco> enderecos = new ArrayList<>();

        String sql = """
            SELECT
                e.id,
                e.cep,
                e.logradouro,
                e.numero,
                e.complemento,
                e.bairro,
                e.cidade,
                e.estado,
                c.id AS cliente_id,
                c.nome AS cliente_nome,
                c.telefone AS cliente_telefone,
                c.email AS cliente_email,
                c.ativo AS cliente_ativo
            FROM enderecos e
            INNER JOIN clientes c ON e.cliente_id = c.id
            ORDER BY e.id
            """;

        try (Connection conexao = DatabaseConnection.conectar();
             PreparedStatement comando = conexao.prepareStatement(sql);
             ResultSet resultado = comando.executeQuery()) {

            while (resultado.next()) {

                com.delivery.model.Cliente cliente =
                    new com.delivery.model.Cliente(
                        resultado.getString("cliente_nome"),
                        resultado.getString("cliente_telefone"),
                        resultado.getString("cliente_email")
                    );

                cliente.setId(resultado.getLong("cliente_id"));
                cliente.setAtivo(resultado.getBoolean("cliente_ativo"));

                Endereco endereco = new Endereco(
                    cliente,
                    resultado.getString("cep"),
                    resultado.getString("logradouro"),
                    resultado.getString("numero"),
                    resultado.getString("complemento"),
                    resultado.getString("bairro"),
                    resultado.getString("cidade"),
                    resultado.getString("estado")
                );

                endereco.setId(resultado.getLong("id"));

                enderecos.add(endereco);
            }
        }

        return enderecos;
    }
}
