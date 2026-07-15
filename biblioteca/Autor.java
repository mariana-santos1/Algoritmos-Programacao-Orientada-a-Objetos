package biblioteca;

public class Autor {

    public Autor(String nome, String nacionalidade){
        this.nome = nome;
        this.nacionalidade = nacionalidade;
    }

    private String nome;
    private String nacionalidade;

    public String getNome(){
        return nome;
    }

    public void setNome(String nome){
        if(nome != null && !nome.isEmpty()){
            this.nome = nome;
        } else {
            System.err.println("Nome inválido!");
        }
    }

    public String getNacionalidade(){
        return nacionalidade;
    }

    public void setNacionalidade(String nacionalidade){
        if(nacionalidade != null && !nacionalidade.isEmpty()){
            this.nacionalidade = nacionalidade;
        } else {
            System.err.println("Nacionalidade inválida!");
        }
    }

}
