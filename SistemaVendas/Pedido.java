public class Pedido {
    
    private final int id;
    private String codigo;
    private double total; 
    private boolean pago;
    private int qtdPedidoProduto;
    private Pagamento pagamento;
    private PedidoProduto[] pedidoProduto;

    public Pedido(int id, String codigo) {
        this.id = id;
        this.codigo = codigo;
        this.total = 0.0;
        this.pago = false;
        this.qtdPedidoProduto = 0;
        this.pedidoProduto = new PedidoProduto[10];
    }

    public int getId() {
        return id;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        if(codigo != null && !codigo.isEmpty()){
            this.codigo = codigo;
        } else {
            System.err.println("Codigo inválido!");
        }
    }

    public double getTotal() {
        return total;
    }

    protected void setTotal(double valor) {
        this.total += valor;
    }

    public boolean isPago() {
        return pago;
    }

    public void efetuarPagamento(Pagamento pagamento) {
        if (pagamento.getValor() == total) {
            this.pago = true;
            this.pagamento = pagamento;
            System.out.println("Pagamento de R$ " + pagamento.getValor() + " realizado com sucesso!");
        } else {
            System.out.println("Valor do pagamento não confere com o valor total do pedido!");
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