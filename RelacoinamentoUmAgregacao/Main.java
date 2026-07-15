package RelacoinamentoUmAgregacao;

public class Main {
    public static void main(String[] args) {

        Editora editoraUm = new Editora("Editora", "Iguatu - CE");
        //editoraUm.ExibirEditora();

        Autor autorUm = new Autor("Machado de Assis", "Brasileira");
        Autor autorDois = new Autor("Machado", "Brasileira");
        //autorUm.ExibirAutor();

        Autor[] autores = {autorUm, autorDois};

        Livro livroUm = new Livro("Título", autores, editoraUm, 2025);
        livroUm.ExibirInformacoes();
		 
	}
}
