package Polimorfismo;

public abstract class Animal {
    
    protected double peso;
    protected int idade;
    protected int membros;

    public Animal(double peso, int idade, int membros) {
        this.peso = peso;
        this.idade = idade;
        this.membros = membros;
    }

    //métodos podem ser abstratos (sem corpo) ou não (com corpo)
    public void locomover(){
        System.out.println("Animal se locomovendo...");
    }

    //public void locomover(); //não pode, mesma assinatura

    public abstract void alimentar();
    public abstract void emitirSom();

    //sobreposição: mesma assinatura, classes diferentes
    //sobrecarga: assinaturas diferentes, mesma classe

}
