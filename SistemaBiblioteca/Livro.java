public class Livro {
    
    private final int id;
    private String isbn;
    private String titulo; 
    private int paginas;
    private boolean emprestado;
    private int qtdLivroAutor;
    private Leitor leitor;
    private LivroAutor[] livroAutor;
    
    public Livro(int id, String isbn, String titulo, int paginas) {
        this.id = id;
        this.isbn = isbn;
        this.titulo = titulo;
        this.paginas = paginas;
        this.emprestado = false;
        this.qtdLivroAutor = 0;
        this.livroAutor = new LivroAutor[100];
    }

    public int getId() {
        return id;
    }

    public String getISBN() {
        return isbn;
    }

    public void setISBN(String isbn) {
        if(isbn != null && !isbn.isEmpty()){
            this.isbn = isbn;
        } else {
            System.err.println("ISBN inválido!");
        }
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        if(titulo != null && !titulo.isEmpty()){
            this.titulo = titulo;
        } else {
            System.err.println("Título inválido!");
        }
    }

    public int getPaginas() {
        return paginas;
    }

    public void setPaginas(int paginas) {
        if(paginas > 0){
            this.paginas = paginas;
        } else {
            System.err.println("Páginas inválidas!");
        }
    }

    public boolean isEmprestado() {
        return emprestado;
    }

    public Leitor getLeitor() {
        return leitor;
    }

    public void setLeitor(Leitor leitor) {
        if(leitor != null){
            this.leitor = leitor;
        } else {
            System.err.println("Leitor inválido!");
        }
    }

    public void registrarEmprestimo(Leitor leitor) {
        if (this.emprestado) {
            System.out.println("O livro \"" + this.titulo + "\" já está emprestado para " + this.leitor.getNome());
        } else {
            this.leitor = leitor;
            this.emprestado = true;
            System.out.println("O livro \"" + this.titulo + "\" foi emprestado para " + leitor.getNome());
        }
    }

    public void devolverLivro() {
        if (!this.emprestado) {
            System.out.println("O livro \"" + this.titulo + "\" não está emprestado.");
        } else {
            String nomeLeitor = this.leitor.getNome();
            this.leitor = null;
            this.emprestado = false;
            System.out.println("O livro \"" + this.titulo + "\" foi devolvido por " + nomeLeitor);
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