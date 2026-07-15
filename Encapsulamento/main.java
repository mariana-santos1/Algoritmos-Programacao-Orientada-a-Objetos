package Encapsulamento;

public class main {

    public static void main(String[] args) {

        ClienteAcademia clienteUm = new ClienteAcademia("João", 20);

        clienteUm.setMensalidade(1100);
        
        System.out.println(clienteUm.getNome());
        System.out.println(clienteUm.getIdade());
        System.out.println(clienteUm.getMensalidade());

        clienteUm.pagarMensalidade(100);
        clienteUm.pagarMensalidade(1200);
    }
}