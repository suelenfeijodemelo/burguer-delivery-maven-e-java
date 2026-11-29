
package com.delivery.dao;

import com.delivery.config.DatabaseConnection;
import com.delivery.model.Pedido;
import com.delivery.model.ItemPedido;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class PedidoDAO {

    public void cadastrar(Pedido pedido) throws SQLException {

        String sqlPedido = """
            INSERT INTO pedidos
            (cliente_id, status, taxa_entrega)
            VALUES (?, ?, ?)
            """;

        String sqlItem = """
            INSERT INTO itens_pedido
            (pedido_id, produto_id, quantidade, preco_unitario)
            VALUES (?, ?, ?, ?)
            """;

        try (Connection conexao = DatabaseConnection.conectar()) {

            // Desativa o commit automático
            conexao.setAutoCommit(false);

            try {

                // 1. Cadastrar o pedido
                try (PreparedStatement comandoPedido =
                    conexao.prepareStatement(
                        sqlPedido,
                        Statement.RETURN_GENERATED_KEYS)) {

                    comandoPedido.setLong(
                        1, pedido.getCliente().getId());

                    comandoPedido.setString(2, "RECEBIDO");

                    comandoPedido.setBigDecimal(
                        3, pedido.getTaxaEntrega());

                    comandoPedido.executeUpdate();

                    // Recuperar o ID do pedido
                    try (ResultSet resultado =
                        comandoPedido.getGeneratedKeys()) {

                        if (resultado.next()) {
                            pedido.setId(resultado.getLong(1));
                        } else {
                            throw new SQLException(
                                "Não foi possível obter o ID do pedido.");
                        }
                    }
                }

                // 2. Cadastrar os itens do pedido
                try (PreparedStatement comandoItem =
                    conexao.prepareStatement(sqlItem)) {

                    for (ItemPedido item : pedido.getItens()) {

                        comandoItem.setLong(
                            1, pedido.getId());

                        comandoItem.setLong(
                            2, item.getProduto().getId());

                        comandoItem.setInt(
                            3, item.getQuantidade());

                        comandoItem.setBigDecimal(
                            4, item.getProduto().getPreco());

                        comandoItem.executeUpdate();
                    }
                }

                // 3. Confirmar todas as operações
                conexao.commit();

                System.out.println("Pedido cadastrado com sucesso!");

            } catch (SQLException | RuntimeException e) {

                // Desfazer as operações em caso de erro
                try {
                    conexao.rollback();
                } catch (SQLException erroRollback) {
                    e.addSuppressed(erroRollback);
                }

                throw e;
            }
        }
    }
}
