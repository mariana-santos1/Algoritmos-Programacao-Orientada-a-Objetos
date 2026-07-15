package Ecommerce;

import java.time.LocalDate;

public abstract class Pagamento {
    
    public enum Status{PENDENTE, CONCLUIDO, CANCELADO}

    protected String nomeCliente;
    protected String descricao;
    protected Status statusAtual;
    protected double valor;
    protected LocalDate dataPagamento;
    
    public Pagamento(String nomeCliente, String descricao, Status statusAtual, double valor, LocalDate dataPagamento) {
        this.nomeCliente = nomeCliente;
        this.descricao = descricao;
        this.statusAtual = statusAtual;
        this.valor = valor;
        this.dataPagamento = dataPagamento;
    }

    public String getNomeCliente() {
        return this.nomeCliente;
    }

    public void setNomeCliente(String nomeCliente) {
        if(nomeCliente != null && !nomeCliente.isEmpty()){
            this.nomeCliente = nomeCliente;
        } else {
            System.out.println("Nome inválido!");
        }
    }

    public String getDescricao() {
        return this.descricao;
    }

    public void setDescricao(String descricao) {
        if(descricao != null && !descricao.isEmpty()){
            this.descricao = descricao;
        } else {
            System.out.println("Descrição inválida!");
        }
    }

    public Status getStatus() {
        return this.statusAtual;
    }

    public void setStatus(Status statusAtual) {
        if(statusAtual != null){
			this.statusAtual = statusAtual;
		} else {
			System.out.println("Status inválido!");
		}
    }

    public double getValor() {
        return this.valor;
    }

    public void setValor(double valor) {
        if(valor >= 0) {
			this.valor = valor;
		} else {
			System.out.println("Valor inválido!");
		}
    }

    public LocalDate getDataPagamento() {
        return this.dataPagamento;
    }

    public void setDataPagamento(LocalDate dataPagamento) {
        if(dataPagamento.isBefore(LocalDate.now())){
            System.out.println("Data inválida");
        } else {
            this.dataPagamento = dataPagamento;
        }
    }

    public abstract void efetuarPagamento(double valorPago);

    public abstract void cancelarPagamento();

    public void relatorio(){
        System.out.println("Nome do cliente:" + this.nomeCliente + "\nDescrição: " + this.descricao + "\nStatus: " + this.statusAtual + "\nValor: " + this.valor + "\nData: " + this.dataPagamento);
    }
}