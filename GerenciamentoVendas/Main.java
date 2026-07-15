package GerenciamentoVendas;

public class Main {
    
    public static void main(String[] args) {
        
        Carro carro = new Carro("Fusca", "123-ABC", 2020, 50, 4);

        Motocicleta motocicleta = new Motocicleta("Honda", "456-DEF", 2019, 40, "Gasolina");

        carro.mostrarDados();

        System.out.println("\n");

        motocicleta.mostrarDados();
    }
}
