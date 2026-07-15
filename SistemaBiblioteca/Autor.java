public class Autor {
    
    private final int id;
    private String nome;
    private int anoNascimento;
    private String email;
    private int qtdLivroAutor;
    private LivroAutor[] livroAutor;
    
    public Autor(int id, String nome, int anoNascimento, String email) {
        this.id = id;
        this.nome = nome;
        this.anoNascimento = anoNascimento;
        this.email = email;
        this.qtdLivroAutor = 0;
        this.livroAutor = new LivroAutor[100];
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

    public int getAnoNascimento() {
        return anoNascimento;
    }

    public void setAnoNascimento(int anoNascimento) {
        if(anoNascimento > 0){
            this.anoNascimento = anoNascimento;
        } else {
            System.err.println("Ano de Nascimento inválido!");
        }
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        if(email != null && !email.isEmpty()){
            this.email = email;
        } else {
            System.err.println("Email inválido!");
        }
    }

    public LivroAutor[] getLivroAutor() {
        LivroAutor[] lista = new LivroAutor[qtdLivroAutor];
        for (int i = 0; i < qtdLivroAutor; i++) {
            lista[i] = livroAutor[i];
        }
        return lista;
    }

    protected void setLivroAutor(LivroAutor livroAutorA) {
        if (qtdLivroAutor == livroAutor.length) {
            LivroAutor[] novoArray = new LivroAutor[livroAutor.length * 2];
            for (int i = 0; i < livroAutor.length; i++) {
                novoArray[i] = livroAutor[i];
            }
            livroAutor = novoArray;
        }
        livroAutor[qtdLivroAutor] = livroAutorA;
        qtdLivroAutor++;
    }
}
