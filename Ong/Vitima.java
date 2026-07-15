package Ong;

public class Vitima implements Validavel{
    
    public Vitima(String nome, String endereco, int idade){
        this.nome = nome;
        this.endereco = endereco;
        this.idade = idade;
    }

    private String nome;
    private String endereco;
    private int idade;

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

    public String getEndereco(){
        return endereco;
    }

    public void setEndereco(String endereco){
        if(endereco != null && !endereco.isEmpty()){
            this.endereco = endereco;
        } else {
            System.err.println("Endereco inválido!");
        }
    }

    public int getIdade(){
        return idade;
    }

    public void setIdade(int idade){
        if(idade >= 0){
            this.idade = idade;
        } else {
            System.err.println("Idade inválida!");
        }
    }

    public boolean validarDados(){
        if(nome != null && endereco != null && idade >= 0){
            return true;
        } else {
            return false;
        }
    }
}