package GestaoImoveis;

public class Main {
    
    public static void main(String[] args) {
        
        Imovel casaUm = new Casa("Rua Um, Bairro Um, N° 01, Iguatu-CE", 20.5, 110000.00, false);

        Imovel apartamentoUm = new Apartamento("Rua Dois, Bairro Dois, N° 02, Iguatu-CE", 18, 95000.00, 6, false);

        // salaComercialUm como SalaComercial para poder alterar o valor de temEstacionamento
        SalaComercial salaComercialUm = new SalaComercial("Rua Três, Bairro Três, N° 03, Iguatu-CE", 16.50, 85000.50, true);

        Imovel terrenoUm = new Terreno("Rua Quatro, Bairro Quatro, n° 04, Iguatu-CE", 25, 150000.20, true);

        Imovel casaDois = new Casa("Rua Cinco, Bairro Cinco, N° 05, Iguatu-CE", 23.5, 120000.00, true);

        System.out.println("Casa sem quintal:");
        casaUm.calcularValorFinal();

        // Polimorfismo de Sobrecarga: Assinaturas diferentes, mesma classe
        System.out.println("Simples");
        casaUm.exibirDetalhes();

        System.out.println("\nCompletos true");
        casaUm.exibirDetalhes(true);

        System.out.println("\nCompletos false");
        casaUm.exibirDetalhes(false);

        System.out.println("\nCompletos true, VF true");
        casaUm.exibirDetalhes(true, true);

        System.out.println("\nCompletos true, VF false");
        casaUm.exibirDetalhes(true, false);

        System.out.println("\nCompletos false, VF true");
        casaUm.exibirDetalhes(false, true);

        System.out.println("\nCompletos false, VF false");
        casaUm.exibirDetalhes(false, false);

        // Polimorfismo de Sobreposição: mesma assinatura, classes diferentes
        System.out.println("\nApartamento com 6 andares e sem elevador:");
        apartamentoUm.calcularValorFinal();

        System.out.println("\nSala comercial com estacionamento:");
        salaComercialUm.calcularValorFinal();

        System.out.println("\nSala comercial sem estacionamento:");
        salaComercialUm.setTemEstacionamento(false);
        salaComercialUm.calcularValorFinal();

        System.out.println("\nTerreno que permite construir");
        terrenoUm.calcularValorFinal();

        System.out.println("\nCasa com quintal");
        casaDois.calcularValorFinal();
    }
}
