package AulaUm;

public class AulaUm {

    public static void main(String[] args) {
        Carro tiggoSete = new Carro();

        tiggoSete.modelo = "SUV";
        tiggoSete.fabricante = "Cherry";
        tiggoSete.cor = "Preto";
        tiggoSete.preco = 145000.00;
        tiggoSete.tanque = 3;
        tiggoSete.ligado = false;

        System.out.println("Modelo do carro: " + tiggoSete.modelo);

        tiggoSete.abastecer();
        tiggoSete.ligar();
        
    }
}