

// Imports das classes do projeto
import com.delivery.model.Cliente;
import com.delivery.model.Endereco;
import com.delivery.enums.StatusPedido;
import com.delivery.model.Pedido;
import com.delivery.model.ItemPedido;
import com.delivery.model.Produto;
import java.math.BigDecimal;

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
    }
    
    
    
}
