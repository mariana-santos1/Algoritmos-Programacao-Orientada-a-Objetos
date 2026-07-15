public class PedidoProduto {
    
    private final int id;
    private Pedido pedido;
    private Produto produto;

    public PedidoProduto(int id, Pedido pedido, Produto produto) {
        this.id = id;
        this.pedido = pedido;
        this.produto = produto;
    }

    public int getId() {
        return id;
    }

    public Pedido getPedido() {
        return pedido;
    }

    public Produto getProduto() {
        return produto;
    }

    public static void adicionarProduto(int id, Pedido pedido, Produto produto) {
        if (pedido != null && produto != null) {
            PedidoProduto pedidoProdutoA = new PedidoProduto(id, pedido, produto);
            pedido.setPedidoProduto(pedidoProdutoA);
            pedido.setTotal(produto.getPreco());
        } else {
            System.err.println("Pedido ou Produto inválido!");
        }
    }
}