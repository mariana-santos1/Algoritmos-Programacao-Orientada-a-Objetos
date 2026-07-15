package Ecommerce;

import java.time.LocalDate;

public class Pix extends Pagamento{
    
    private String chave;
    private String banco;
    
    public Pix(String nomeCliente, String descricao, Status statusAtual, double valor, LocalDate dataPagamento, String chave, String banco) {
        super(nomeCliente, descricao, statusAtual, valor, dataPagamento);
        this.chave = chave;
        this.banco = banco;
    }

    public String getChave() {
        return this.chave;
    }

    public void setChave(String chave) {
        if(chave != null && !chave.isEmpty()){
            this.nomeCliente = chave;
        } else {
            System.out.println("Chave inválida!");
        }
    }

    public String getBanco() {
        return this.banco;
    }

    public void setBanco(String banco) {
        if(banco != null && !banco.isEmpty()){
            this.nomeCliente = banco;
        } else {
            System.out.println("Banco inválido!");
        }
    }

    @Override
    public void efetuarPagamento(double valorPago){
        if(chave == null){
            System.out.println("Chave inválida!");
        } else if(valorPago >= valor){
            if(statusAtual != Pagamento.Status.CONCLUIDO){
                statusAtual = Pagamento.Status.CONCLUIDO;
                System.out.println("Pagamento efetuado!");
            }
            } else {
                System.out.println("Valor insuficiente!");
            }
    }

    @Override
    public void cancelarPagamento(){
        if(statusAtual != Pagamento.Status.CANCELADO){
            statusAtual = Pagamento.Status.CANCELADO;
        } else {
            System.out.println("Pagamento já cancelado!");
        }
    }

    @Override
    public void relatorio(){
        System.out.println("- Relatório -");
        super.relatorio();
        System.out.println("Chave: " + this.chave + "\nBanco: " + this.banco);
    }

    public void gerarComprovante(){
        if(statusAtual == Pagamento.Status.CONCLUIDO){
            relatorio();
        } else {
            System.out.println("Pagamento não está concluído!");
        }
    }
}
