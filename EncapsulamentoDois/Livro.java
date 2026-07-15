package EncapsulamentoDois;

public class Livro implements Emprestavel{

    public Livro(String titulo, String autor, int anoPublicacao, int exemplares){
        this.titulo = titulo;
        this.autor = autor;
        this.anoPublicacao = anoPublicacao;
        this.disponivel = true;
        this.exemplares = exemplares;
    }
    
    private String titulo;
    private String autor;
    private int anoPublicacao;
    private boolean disponivel;
    private int exemplares;

    public String getTitulo(){
        return titulo;
    }

    public void setTitulo(String titulo){
        if(titulo != null && !titulo.isEmpty()){
            this.titulo = titulo;
            System.out.println("Título atualizado!");
        } else {
            System.err.println("Titulo inválido!");
        }
    }

    public String getAutor(){
        return autor;
    }

    public void setAutor(String autor){
        if(autor != null && !autor.isEmpty()){
            this.autor = autor;
            System.out.println("Autor atualizado!");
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
            System.out.println("Ano de Publicação atualizado!");
        } else {
            System.err.println("Ano de Publicação inválido!");
        }
    }

    public boolean isDisponivel(){
        return disponivel;
    }

    public int getExemplares(){
        return exemplares;
    }

    public void setExemplares(int exemplares){
        if(exemplares >= 0){
            this.exemplares = exemplares;
            if(this.exemplares == 0){
                this.disponivel = false;
            } else {
                this.disponivel = true;
            }
            System.out.println("Quantidade de exemplares atualizada!");
        } else {
            System.err.println("Quantidade inválida!");
        }
    }

    @Override
    public boolean podeEmprestar(){
        if(disponivel == true && exemplares >= 1){
            return true;
        } else {
            return false;
        }
    }
    
}
