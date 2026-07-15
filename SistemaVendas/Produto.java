public class Produto {
    
    private final int id;
    private String nome;
    private String tipo;
    private double preco;
    private int qtdPedidoProduto;
    private PedidoProduto[] pedidoProduto;

    public Produto(int id, String nome, String tipo, double preco) {
        this.id = id;
        this.nome = nome;
        this.tipo = tipo;
        this.preco = preco;
        this.qtdPedidoProduto = 0;
        this.pedidoProduto = new PedidoProduto[10];
    }

    public int getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        if(nome != null && !nome.isEmpty()){
            this.nome = nome;
        } else {
            System.err.println("Nome inválido!");
        }
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        if(tipo != null && !tipo.isEmpty()){
            this.tipo = tipo;
        } else {
            System.err.println("Tipo inválido!");
        }
    }

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        if(preco > 0){
            this.preco = preco;
        } else {
            System.err.println("Preço inválido!");
        }
    }

    public PedidoProduto[] getPedidoProduto() {
        PedidoProduto[] lista = new PedidoProduto[qtdPedidoProduto];
        for (int i = 0; i < qtdPedidoProduto; i++) {
            lista[i] = pedidoProduto[i];
        }
        return lista;
    }

    protected void setPedidoProduto(PedidoProduto pedidoProdutoA) {
        if (qtdPedidoProduto == pedidoProduto.length) {
            PedidoProduto[] novoArray = new PedidoProduto[pedidoProduto.length * 2];
            for (int i = 0; i < pedidoProduto.length; i++) {
                novoArray[i] = pedidoProduto[i];
            }
            pedidoProduto = novoArray;
        }
        pedidoProduto[qtdPedidoProduto] = pedidoProdutoA;
        qtdPedidoProduto++;
    }
}
