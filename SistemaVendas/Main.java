public class Main {
    
    public static void main(String[] args) {

        Produto produtoUm = new Produto(1, "Caderno", "Papelaria", 30.0);
        Produto produtoDois = new Produto(2, "Teclado", "Periférico", 110.0);
        Produto produtoTres = new Produto(3, "Telefone", "Eletrônico", 700.0);
        Produto produtoQuatro = new Produto(4, "Notebook", "Eletrônico", 4500.0);
        Produto produtoCinco = new Produto(5, "Cafeteira", "Eletrodoméstico", 350.0);

        Cliente clienteUm = new Cliente(1, "Maria Santos", 20, "mariasantos@gmail.com");
        Cliente clienteDois = new Cliente(2, "João Silva", 21, "joaosilva@gmail.com");

        Endereco enderecoUm = new Endereco(1, "Rua Primeira", "10", "Casa", "11111-000", "Iguatu", "CE");
        Endereco enderecoDois = new Endereco(2, "Rua Segunda", "20", "Apartamento 45", "22222-000", "Fortaleza", "CE");

        clienteUm.adicionarEndereco(enderecoUm);
        clienteDois.adicionarEndereco(enderecoDois);

        Pedido pedidoUm = new Pedido(1, "P0001");
        Pedido pedidoDois = new Pedido(2, "P0002");

        clienteUm.adicionarPedido(pedidoUm);
        clienteDois.adicionarPedido(pedidoDois);

        PedidoProduto.adicionarProduto(1, pedidoUm, produtoUm);
        PedidoProduto.adicionarProduto(2, pedidoUm, produtoTres);
        PedidoProduto.adicionarProduto(3, pedidoUm, produtoCinco);

        PedidoProduto.adicionarProduto(4, pedidoDois, produtoDois);
        PedidoProduto.adicionarProduto(5, pedidoDois, produtoQuatro);

        Pagamento pagamentoUm = new Pagamento(1, pedidoUm.getTotal());
        Pagamento pagamentoDois = new Pagamento(2, pedidoDois.getTotal());

        pedidoUm.efetuarPagamento(pagamentoUm);
        pedidoDois.efetuarPagamento(pagamentoDois);

        for (Cliente clientes : new Cliente[]{clienteUm, clienteDois}) {
            System.out.println("\nCliente:" + clientes.getNome() + "\nEmail: " + clientes.getEmail());

            Pedido[] pedidos = clientes.getPedidos();

            for (Pedido pedido : pedidos) {
                System.out.println("Pedido " + pedido.getCodigo() + "\nValor total: R$ " + pedido.getTotal() + "\nPago: " + pedido.isPago());

                System.out.println("Produtos:");
                for (PedidoProduto pedidosProdutos : pedido.getPedidoProduto()) {
                    System.out.println("- " + pedidosProdutos.getProduto().getNome() + " por R$ " + pedidosProdutos.getProduto().getPreco());
                }
            }

            System.out.println("Endereços:");
            for (Endereco enderecos : clientes.getEnderecos()) {
                System.out.println("- " + enderecos.getNomeRua() + ", " + enderecos.getNumero() + " - " + enderecos.getCidade());
            }
        }
    }
}