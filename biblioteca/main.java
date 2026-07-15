package biblioteca;

public class main {
    
    public static void main(String[] args) {

        Autor autorUm = new Autor("Machado de Assis", "Brasileira");
        
        Livro livroUm = new Livro("Dom Casmurro", autorUm, 1899, "859431860X");

        livroUm.exibirInformacoes();

    }
}