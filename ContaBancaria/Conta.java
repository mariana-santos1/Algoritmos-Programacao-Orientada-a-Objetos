package ContaBancaria;

public class Conta {
    
    public Conta() {
        this.ativa = true;
        this.setDepositar(10);
    }

    public Conta(String titular) {
        this.ativa = true;
        this.titular = titular;
    }

    public Conta(String titular, int numeroConta) {
        this.titular = titular;
        this.numeroConta = numeroConta;
        this.saldo = 0;
        this.ativa = true;
    }

    private String titular;
    private int numeroConta;
    private double saldo;
    private boolean ativa;

    public void setDepositar(double valor) {
        if(valor>0){
            saldo += valor;
            System.out.println("Depósito de R$" + valor + " realizado com sucesso!");
        } else {
            System.err.println("Valor inválido!");
        }
    }

    public double getSaldo() {
        return saldo;
    }

    public void setTitular(String titular) {
        if(titular != null && !titular.isEmpty()) {
            this.titular = titular;
        } else {
            System.err.println("Nome do titular inválido!");
        }
    }

    public String getTitular(){
        return this.titular;
    }

    public boolean isAtiva() {
        return this.ativa;
    }

    public void desativarConta() {
        if(this.ativa) {
            this.ativa = false;
            System.out.println("Conta desativada!");
        } else {
            System.out.println("Conta já desativada!");
        }
    }
}