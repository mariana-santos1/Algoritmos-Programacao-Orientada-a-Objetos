package AnaliseDadosClientes;

import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {
        
        Cliente clientePF = new ClientePF("Maria Silva", "mariasilva@gmail.com", 8, 75.50, 65);

        Cliente clientePJ = new ClientePJ("João LTda", "joaoempresa@gmail.com", 12, 250.00, 70000.00);

        // Pode mudar o tipo de cliente: Cliente lead = new ClientePF("José Santos", "josesantos@gmail.com", 1, 100, 4);
        Cliente lead = new Lead("José Santos", "josesantos@gmail.com", 1, 100, 4);

        Cliente clientePremium = new ClientePremium("Ana Souza", "anasouza@gmail.com", 6, 200.75, 250000.80);

        System.out.println("Detalhes completos de clientePF:");
        clientePF.exibirInformações(true);

        System.out.println();

        System.out.println("Detalhes completos e Score Final de clietePJ:");
        clientePJ.exibirInformações(true, true);
        clientePJ.classificarCliente();

        System.out.println();

        ArrayList<Cliente> clientes = new ArrayList<>();
        clientes.add(clientePF);
        clientes.add(clientePJ);
        clientes.add(lead);
        clientes.add(clientePremium);

        for(Cliente c : clientes){
            System.out.println("----------------------------------------");
            c.exibirInformações();

            System.out.println("\n- Método calcularScoreFinal(): ");
            System.out.println("Score Final: " + c.calcularScoreFinal());
            c.classificarCliente();
        }

    }
}