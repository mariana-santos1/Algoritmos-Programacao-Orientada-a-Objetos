package Produto;

public class Produto {

    public Produto() {
        this.ativo = true;
    }

    public Produto(String categoria){
        this.categoria = categoria;
        this.ativo = true;
    }

    public Produto(String nome, double preco, int quantidade, String categoria) {
        this.nome = nome;
        this.preco = preco;
        this.quantidade = quantidade;
        this.categoria = categoria;
        this.ativo = true;
    }

    private String nome;
    private double preco;
    private int quantidade;
    private String categoria;
    private boolean ativo;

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

    public int getQuantidade(){
        return quantidade;
    }

    public void setQuantidade(int quantidade){
        if(quantidade > 0){
            this.quantidade = quantidade;
        } else {
            System.err.println("Quantidade inválida!");
        }
    }

    public boolean isAtivo() {
        return this.ativo;
    }

    public void desativarProduto() {
        if(this.ativo) {
            this.ativo = false;
            System.out.println("Produto desativado!");
        } else {
            System.err.println("Produto já desativado!");
        }
    }

    public void exibirInformacoes() {
        if(this.nome != null && !nome.isEmpty()){
            System.out.println("Nome: " + nome);
            System.out.println("Preço: " + preco);
            System.out.println("quantidade: " + quantidade);
            System.out.println("Categoria: " + categoria);
            System.out.println("Ativo?: " + ativo);
        } else {
            System.err.println("Produto não cadastrado!");
        }
    }
}