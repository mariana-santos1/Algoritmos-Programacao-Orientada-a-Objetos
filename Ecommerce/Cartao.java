package Ecommerce;

import java.time.LocalDate;

public class Cartao extends Pagamento{
    
    private String nomeTitular;
    private String numeroCartao;
    private int cvv;
    private LocalDate validade;
    
    public Cartao(String nomeCliente, String descricao, Status statusAtual, double valor, LocalDate dataPagamento,
            String nomeTitular, String numeroCartao, int cvv, LocalDate validade) {
        super(nomeCliente, descricao, statusAtual, valor, dataPagamento);
        this.nomeTitular = nomeTitular;
        this.numeroCartao = numeroCartao;
        this.cvv = cvv;
        this.validade = validade;
    }

    public String getNomeTitular() {
        return this.nomeTitular;
    }

    public void setNomeTitular(String nomeTitular) {
        if(nomeTitular != null && !nomeTitular.isEmpty()){
            this.nomeCliente = nomeTitular;
        } else {
            System.out.println("Nome inválido!");
        }
    }

    public String getNumeroCartao() {
        return this.numeroCartao;
    }

    public void setNumeroCartao(String numeroCartao){
        if(nomeTitular != null && !numeroCartao.isEmpty()){
            this.nomeCliente = numeroCartao;
        } else {
            System.out.println("Número de cartão inválido!");
        }
    }

    public int getCvv() {
        return this.cvv;
    }

    public void setCvv(int cvv) {
        if(cvv >= 0) {
			this.cvv = cvv;
		} else {
			System.out.println("CVV inválido!");
		}
    }

    public LocalDate getValidade() {
        return this.validade;
    }

    public void setValidade(LocalDate validade) {
        this.validade = validade;
    }

    @Override
    public void efetuarPagamento(double valorPago){
        if(validade.isBefore(LocalDate.now())){
            System.out.println("Cartão inválido!");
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
        System.out.println("Nome do titular: " + this.nomeCliente + "\nNúmero: " + this.numeroCartao + "\nCVV: " + this.cvv + "\nValidade: " + this.validade);
    }
}