package Produto;

public class ProdutoSistema {
    
    public static void main(String[] args) {
        
        Produto produtoUm = new Produto();
        produtoUm.setNome("Camisa");
        System.out.println("Produto: " + produtoUm.getNome());
        produtoUm.exibirInformacoes();

        Produto produtoDois = new Produto("Calça", 30.0, 50, "Vestuário");
        produtoDois.exibirInformacoes();

        Produto produtoTres = new Produto("Perfumaria");
        produtoTres.setNome("Perfume");
        produtoTres.setPreco(50.0);
        produtoTres.setQuantidade(10);
        produtoTres.exibirInformacoes();
    }
}