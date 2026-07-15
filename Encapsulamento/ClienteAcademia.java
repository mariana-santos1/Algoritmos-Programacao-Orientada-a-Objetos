package Encapsulamento;

public class ClienteAcademia implements ContaCliente{
    
    public ClienteAcademia(String nome, int idade){
        this.nome = nome;
        this.idade = idade;
    }

    private String nome;
    private int idade;
    private double mensalidade;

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

    public int getIdade(){
        return idade;
    }

    public void setIdade(int idade){
        if(idade > 12){
            this.idade = idade;
        } else {
            System.err.println("Idade inválida!");
        }
    }

    public double getMensalidade(){
        return mensalidade;
    }

    public void setMensalidade(double mensalidade){
        if(mensalidade > 0){
            this.mensalidade = mensalidade;
        } else {
            System.err.println("Mensalidade inválida!");
        }
    }

    @Override
    public void pagarMensalidade(double mensalidade){
        if(mensalidade == this.mensalidade){
            System.out.println("Mensalidade paga!");
        } else if(mensalidade > this.mensalidade){
            double retorno = mensalidade - this.mensalidade;
            System.out.println("Mensalidade paga! Você recebe: " + retorno + " R$ de volta!");
        }else {
            System.err.println("Valor insuficiente!");
        }
    }
}
