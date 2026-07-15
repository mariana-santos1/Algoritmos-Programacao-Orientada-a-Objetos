public class Leitor {

    private final int id;
    private String nome;
    private int idade;
    private int qtdLivros;
    private Livro[] livro;

    public Leitor(int id, String nome, int idade) {
        this.id = id;
        this.nome = nome;
        this.idade = idade;
        this.qtdLivros = 0;
        this.livro = new Livro[10];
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

    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        if(idade > 0){
            this.idade = idade;
        } else {
            System.err.println("Idade inválida!");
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
