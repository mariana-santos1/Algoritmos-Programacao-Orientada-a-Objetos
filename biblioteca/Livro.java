package biblioteca;

public class Livro {
    
    public Livro(String titulo, Autor autor, int anoPublicacao, String isbn){
        this.titulo = titulo;
        this.autor = autor;
        this.anoPublicacao = anoPublicacao;
        this.isbn = isbn;
    }

    private String titulo;
    private Autor autor;
    private int anoPublicacao;
    private String isbn;

    public String getTitulo(){
        return titulo;
    }

    public void setTitulo(String titulo){
        if(titulo != null && !titulo.isEmpty()){
            this.titulo = titulo;
        } else {
            System.err.println("Título inválido!");
        }
    }

    public Autor getAutor(){
        return autor;
    }

    public void setAutor(Autor autor){
        if(autor != null){
            this.autor = autor;
        } else {
            System.err.println("Autor inválido!");
        }
    }

    public int getAnoPublicacao(){
        return anoPublicacao;
    }

    public void setAnoPublicacao(int anoPublicacao){
        if(anoPublicacao > 0){
            this.anoPublicacao = anoPublicacao;
        } else {
            System.err.println("Ano de publicação inválido!");
        }
    }

    public String getIsbn(){
        return isbn;
    }

    public void setIsbn(String isbn){
        if(isbn != null && !isbn.isEmpty()){
            this.isbn = isbn;
        } else {
            System.err.println("Isbn inválido!");
        }
    }

    public void exibirInformacoes(){
        System.out.println("Título: " + getTitulo());
        System.out.println("Autor: " + getAutor().getNome());
        System.out.println("Ano da primeira publicacão: " + getAnoPublicacao());
        System.out.println("ISBN: " + getIsbn());

        System.out.println("Nome: " + getAutor().getNome());
        System.out.println("Nacionalidade: " + getAutor().getNacionalidade());

    }
}
