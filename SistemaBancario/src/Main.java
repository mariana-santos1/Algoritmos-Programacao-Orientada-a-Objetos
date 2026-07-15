public class Main {
    public static void main(String[] args) {

        // Criando o banco
        Banco banco = new Banco("Banco Caos S/A");

        // Criando clientes
        Cliente cliente1 = new Cliente("Andressa", "111.111.111-11");
        Cliente cliente2 = new Cliente("Maria", "222.222.222-22");
        Cliente cliente3 = new Cliente("Bianca", "333.333.333-33");

        // Adicionando clientes ao banco
        banco.addCliente(cliente1);
        banco.addCliente(cliente2);
        banco.addCliente(cliente3);

        // Criando contas
        ContaCorrente cc1 = new ContaCorrente("1001", 2000.0, cliente1, 500.0);
        ContaPoupanca cp1 = new ContaPoupanca("2001", 1500.0, cliente1, 0.02);

        ContaCorrente cc2 = new ContaCorrente("1002", 1000.0, cliente2, 300.0);
        ContaPoupanca cp2 = new ContaPoupanca("2002", 3000.0, cliente3, 0.03);

        // Adicionando contas aos clientes
        cliente1.addConta(cc1);
        cliente1.addConta(cp1);
        cliente2.addConta(cc2);
        cliente3.addConta(cp2);

        // Adicionando contas ao banco
        banco.addConta(cc1);
        banco.addConta(cp1);
        banco.addConta(cc2);
        banco.addConta(cp2);

        // ===== Testando operações =====
        System.out.println("\n=== Depósito ===");
        cc1.depositar(500);

        System.out.println("\n=== Saque ===");
        cc2.sacar(200);

        System.out.println("\n=== Transferência ===");
        cc1.transferir(cc2, 300);

        System.out.println("\n=== Rendimento da Poupança ===");
        cp1.calcularRendimento();

        // ===== Listagens =====
        System.out.println("\n=== Todos os clientes ===");
        banco.listarClientes();

        System.out.println("\n=== Clientes com Conta Corrente ===");
        banco.listarClientesCorrente();

        System.out.println("\n=== Clientes com Conta Poupança ===");
        banco.listarClientesPoupanca();

        // ===== Cancelando e inativando =====
        System.out.println("\n=== Cancelando conta da Maria ===");
        cliente2.cancelarConta(cc2);

        System.out.println("\n=== Listagem final ===");
        banco.listarClientes();
    }
}
