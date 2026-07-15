public class Biblioteca {
    
    private final int id;
    private String nome;
    private Endereco endereco;
    private int qtdLivros;
    private Livro[] livro;

    public Biblioteca(int id, String nome) {
        this.id = id;
        this.nome = nome;
        this.qtdLivros = 0;
        this.livro = new Livro[100];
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

    public Endereco getEndereco() {
        return endereco;
    }

    public void setEndereco(Endereco endereco) {
        if(endereco != null){
            this.endereco = endereco;
        } else {
            System.err.println("Endereco inválido!");
        }
    }

    public Livro[] getLivro() {
        Livro[] lista = new Livro[qtdLivros];
        for (int i = 0; i < qtdLivros; i++) {
            lista[i] = livro[i];
        }
        return lista;
    }

    protected void setLivro(Livro livroAutorA) {
        if (qtdLivros == livro.length) {
            Livro[] novoArray = new Livro[livro.length * 2];
            for (int i = 0; i < livro.length; i++) {
                novoArray[i] = livro[i];
            }
            livro = novoArray;
        }
        livro[qtdLivros] = livroAutorA;
        qtdLivros++;
    }
}
