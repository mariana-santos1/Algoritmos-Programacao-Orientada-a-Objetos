public class LivroAutor {
    
    private final int id;
    private Livro livro;
    private Autor autor;
    
    public LivroAutor(int id, Livro livro, Autor autor) {
        this.id = id;
        this.livro = livro;
        this.autor = autor;
    }
    
    public int getId() {
        return id;
    }

    public Livro getLivro() {
        return livro;
    }

    public Autor getAutor() {
        return autor;
    }

}