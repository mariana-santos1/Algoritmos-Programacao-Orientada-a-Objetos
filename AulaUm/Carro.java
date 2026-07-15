package AulaUm;

public class Carro {
    String modelo;
    String fabricante;
    double preco;
    protected String cor;
    int tanque;
    boolean ligado;

    public void abastecer(){
        if(tanque < 5){
            System.out.println("Abasteça!!");
        } else {
            System.out.println("Não abasteça!!");
        }
    }

    public void ligar(){
        if(!ligado) {
            ligado = true;
            System.out.println("Carro ligado!");
        } else {
            System.out.println("Carro desligado!");
        }
    }
}
