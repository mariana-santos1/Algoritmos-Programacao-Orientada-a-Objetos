package listadois;

public class Livro {

    private String titulo;
    private String autor;
    private int paginas;
    private int anoPublicacao;
    private String editora;
    private boolean emprestimo;
    private boolean venda;

    public Livro(String titulo, String autor, int paginas, int anoPublicacao, String editora) {
        this.titulo = titulo;
        this.autor = autor;
        this.paginas = paginas;
        this.anoPublicacao = anoPublicacao;
        this.editora = editora;
        this.emprestimo = false;
        this.venda = false;
    }

    public String getTitulo(){
        return titulo;
    }

    public void setTitulo(String titulo){
        if(titulo != null && !titulo.isEmpty()){
            this.titulo = titulo;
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
        } else {
            System.err.println("Autor inválido!");
        }
    }

    public int getPaginas(){
        return paginas;
    }

    public void setPaginas(int paginas){
        if(paginas > 0){
            this.paginas = paginas;
        } else {
            System.err.println("Páginas inválidas!");
        }
    }

    public int getAno(){
        return anoPublicacao;
    }

    public void setAno(int anoPublicacao){
        if(anoPublicacao > 0){
            this.anoPublicacao = anoPublicacao;
        } else {
            System.err.println("Ano inválido!");
        }
    }

    public String getEditora(){
        return editora;
    }

    public void setEditora(String editora){
        if(editora != null && !editora.isEmpty()){
            this.editora = editora;
        } else {
            System.err.println("Editora inválida!");
        }
    }

    public boolean isEmprestimo() {
        return emprestimo;
    }

    public void emprestar(){
        if(!emprestimo) {
            this.emprestimo = true;
            System.out.println("Livro emprestado!");
        } else {
            System.err.println("Livro já emprestado!");
        }
    }

    public void devolver(){
        if(emprestimo) {
            this.emprestimo = false;
            System.out.println("Livro devolvido!");
        } else {
            System.err.println("Livro já devolvido!");
        }
    }

    public boolean isVenda() {
        return venda;
    }

    public void vender(){
        if(!venda) {
            this.venda = true;
            System.out.println("Livro vendido!");
        } else {
            System.err.println("Livro já vendido!");
        }
    }
}