package ControleAcesso;

public class main {
    
    public static void main(String[] args) {

        CartaoAcesso cartaoUm = new CartaoAcesso(0001, "João", 1);
        CartaoAcesso cartaoDois = new CartaoAcesso(0002, "Maria", 5);

        System.out.println(cartaoUm.getNomeUsuario());
        System.out.println(cartaoDois.getNomeUsuario());

        cartaoUm.permitirAcesso();
        cartaoDois.permitirAcesso();

        cartaoDois.desativarCartao();

        cartaoDois.permitirAcesso();
    }
}