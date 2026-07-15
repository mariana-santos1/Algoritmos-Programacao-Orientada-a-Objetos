package ContaBancaria;

public class ContaBancaria {
    
    public static void main(String[] args) {
        
        Conta contaUm = new Conta();
        contaUm.setTitular("Karlos");
        System.out.println("Meu saldo: " + contaUm.getSaldo());
        System.out.println("Titular da conta: " + contaUm.getTitular());
        System.out.println("Ativa? " + contaUm.isAtiva());

        Conta contaDois = new Conta("Maria");
        System.out.println("Meu saldo: " + contaDois.getSaldo());
        System.out.println("Titular da conta: " + contaDois.getTitular());
        System.out.println("Ativa? " + contaDois.isAtiva());

    }
}