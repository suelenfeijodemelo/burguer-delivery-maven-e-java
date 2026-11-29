

// Imports das classes do projeto
import com.delivery.model.Cliente;
import com.delivery.model.Endereco;
import com.delivery.enums.StatusPedido;
import com.delivery.model.Pedido;
import com.delivery.model.ItemPedido;
import com.delivery.model.Produto;
import java.math.BigDecimal;
import com.delivery.config.DatabaseConnection;
import java.sql.Connection;
import java.sql.SQLException;
import com.delivery.dao.ClienteDAO;
import java.sql.SQLException;
import com.delivery.dao.ProdutoDAO;
import com.delivery.dao.EnderecoDAO;
import com.delivery.model.Cliente;
import com.delivery.model.Endereco;
public class Main {

    public static void main(String[] args) {

        // =========================
        // CADASTRO DO CLIENTE
        // =========================

        Cliente cliente = new Cliente(
            "Maria Silva",
            "81999999999",
            "maria@email.com"
        );

        // =========================
        // CADASTRO DO ENDEREÇO
        // =========================

        Endereco endereco = new Endereco(
            cliente,
            "50000-000",
            "Rua das Flores",
            "120",
            "Casa",
            "Boa Vista",
            "Recife",
            "PE"
        );

        // =========================
        // EXIBIÇÃO
        // =========================

        cliente.exibirCliente();
        endereco.exibirEndereco();

        // =========================
        // TESTANDO ENUM
        // =========================

        StatusPedido status = StatusPedido.RECEBIDO;

        System.out.println("Status do pedido: " + status);
        
        
        Produto hamburguer = new Produto(
        	    "X-Bacon",
        	    "Pão, carne, queijo e bacon",
        	    new BigDecimal("23.00"),
        	    "Hambúrguer"
        	);

        	Produto batata = new Produto(
        	    "Batata Frita",
        	    "Porção de batata frita",
        	    new BigDecimal("12.00"),
        	    "Acompanhamento"
        	);

        	Pedido pedido = new Pedido(cliente);

        	pedido.adicionarItem(hamburguer, 2);
        	pedido.adicionarItem(batata, 1);

        	pedido.exibirPedido();
        	
        	// Testando conexão com PostgreSQL usando jdbc
        	try (Connection conexao = DatabaseConnection.conectar()) {

        	    System.out.println("Conexão com PostgreSQL realizada!");
        	    System.out.println("Banco de dados: " + conexao.getCatalog());

        	} catch (SQLException e) {

        	    System.out.println("Erro ao conectar ao banco de dados:");
        	    e.printStackTrace();

        	}
        	
        	
        	// Cadastrando cliente no PostgreSQL

        	try {

        	    ClienteDAO clienteDAO = new ClienteDAO();

        	    clienteDAO.cadastrar(cliente);

        	    System.out.println("Cliente cadastrado com sucesso!");
        	    System.out.println("ID gerado pelo banco: " + cliente.getId());

        	    // Consultando clientes cadastrados
        	    System.out.println("\n===== CLIENTES CADASTRADOS =====");

        	    for (Cliente c : clienteDAO.listarTodos()) {
        	        System.out.println("ID: " + c.getId());
        	        System.out.println("Nome: " + c.getNome());
        	        System.out.println("Telefone: " + c.getTelefone());
        	        System.out.println("E-mail: " + c.getEmail());
        	        System.out.println("-------------------------");
        	    }

        	} catch (SQLException e) {
        	    System.out.println("Erro ao cadastrar ou consultar cliente:");
        	    e.printStackTrace();
        	}
        	
        	/* ======================
        	 * TESTANDO PRODUTODAO
        	 ========================
        	 */
        	
        	try {

        	    ProdutoDAO produtoDAO = new ProdutoDAO();

        	    Produto hamburguerProduto = new Produto(
        	        "X-Bacon",
        	        "Pão, carne, queijo e bacon",
        	        new BigDecimal("23.00"),
        	        "Hambúrguer"
        	    );

        	    produtoDAO.cadastrar(hamburguerProduto);

        	    System.out.println("Produto cadastrado!");
        	    System.out.println("ID gerado: " + hamburguerProduto.getId());

        	    // Listar produtos
        	    System.out.println("\n===== PRODUTOS CADASTRADOS =====");

        	    for (Produto p : produtoDAO.listarTodos()) {

        	        System.out.println("ID: " + p.getId());
        	        System.out.println("Nome: " + p.getNome());
        	        System.out.println("Preço: R$ " + p.getPreco());
        	        System.out.println("Categoria: " + p.getCategoria());
        	        System.out.println("Disponível: " + p.isDisponivel());

        	        System.out.println("-------------------------");
        	    }

        	    // Buscar produto pelo ID
        	    Produto encontrado = produtoDAO.buscarPorId(hamburguerProduto.getId());

        	    if (encontrado != null) {
        	        System.out.println("Produto encontrado: " + encontrado.getNome());
        	    }

        	} catch (SQLException e) {

        	    System.out.println("Erro ao trabalhar com produtos:");
        	    e.printStackTrace();

        	}
        	
        	try {
        	    // Recuperar um cliente já cadastrado no banco
        	    ClienteDAO clienteDAO = new ClienteDAO();

        	    Cliente clienteCadastrado = clienteDAO.listarTodos().get(0);

        	    // Criar um endereço para esse cliente
        	    Endereco enderecoCadastrado = new Endereco(
        	        clienteCadastrado,
        	        "50000-000",
        	        "Rua das Flores",
        	        "100",
        	        "Casa",
        	        "Boa Vista",
        	        "Recife",
        	        "PE"
        	    );

        	    // Cadastrar o endereço
        	    EnderecoDAO enderecoDAO = new EnderecoDAO();

        	    enderecoDAO.cadastrar(enderecoCadastrado);

        	    System.out.println("Endereço cadastrado!");
        	    System.out.println("ID do endereço: " + enderecoCadastrado.getId());

        	    // Listar endereços
        	    for (Endereco e : enderecoDAO.listarTodos()) {
        	        e.exibirEndereco();
        	    }

        	} catch (Exception e) {
        	    System.out.println("Erro ao cadastrar endereço:");
        	    e.printStackTrace();
        	}
        	
    }
    
    
    
}
