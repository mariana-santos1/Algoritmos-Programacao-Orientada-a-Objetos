package listadois;

public class Produto {

    private String nome;
    private double preco;
    private int qtdEstoque;
    private String categoria;
    private String fornecedor;

    public Produto(String nome, double preco, int qtdEstoque, String categoria, String fornecedor) {
        this.nome = nome;
        this.preco = preco;
        this.qtdEstoque = qtdEstoque;
        this.categoria = categoria;
        this.fornecedor = fornecedor;
    }

    public String getNome(){
        return nome;
    }

    public void setNome(String nome){
        if(nome != null && !nome.isEmpty()){
            this.nome = nome;
        } else {
            System.err.println("Nome inválido!");
        }
    }

    public double getPreco(){
        return preco;
    }

    public void setPreco(double preco){
        if(preco > 0){
            this.preco = preco;
        } else {
            System.err.println("Preço inválido");
        }
    }

    public int getQtdEstoque(){
        return qtdEstoque;
    }

    public void setQtdEstoque(int qtdEstoque){
        if(qtdEstoque > 0){
            this.qtdEstoque = qtdEstoque;
        } else {
            System.err.println("Quantidade inválida!");
        }
    }

    public String getCategoria(){
        return categoria;
    }

    public void setCategoria(String categoria){
        if(categoria != null && !categoria.isEmpty()){
            this.categoria = categoria;
        } else {
            System.err.println("Categoria inválida!");
        }
    }

    public String getFornecedor(){
        return fornecedor;
    }

    public void setFornecedor(String fornecedor){
        if(fornecedor != null && !fornecedor.isEmpty()){
            this.fornecedor = fornecedor;
        } else {
            System.err.println("Fornecedor inválido!");
        }
    }

    public void adicionarEstoque(int quantidade){
        if(quantidade > 0){
            this.qtdEstoque += quantidade;
            System.out.println("Produtos adicionados!");
        } else {
            System.err.println("Quantidade inválida!");
        }
    }

    public void removerEstoque(int quantidade) {
        if(quantidade > 0 && quantidade <= this.qtdEstoque) {
            this.qtdEstoque -= quantidade;
            System.out.println("Produtos removidos!");
        } else {
            System.err.println("Quantidade inválida!");
        }
    }

    public void aplicarDesconto(double porcentagem){
        if(porcentagem > 0 && porcentagem <= 100){
            preco -= preco * (porcentagem/100);
            System.out.println("Desconto aplicado! Valor final: " + preco);
        } else {
            System.err.println("Desconto inválido!");
        }
    }
}