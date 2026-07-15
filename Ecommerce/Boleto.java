package Ecommerce;

import java.time.LocalDate;

public class Boleto extends Pagamento{
    
    private String codigoDeBarras;
    private double juros;
    private LocalDate dataVencimento;
    
    public Boleto(String nomeCliente, String descricao, Status statusAtual, double valor, LocalDate dataPagamento,
            String codigoDeBarras, double juros, LocalDate dataVencimento) {
        super(nomeCliente, descricao, statusAtual, valor, dataPagamento);
        this.codigoDeBarras = codigoDeBarras;
        this.juros = juros;
        this.dataVencimento = dataVencimento;
    }

    public String getCodigoDeBarras() {
        return this.codigoDeBarras;
    }

    public void setCodigoDeBarras(String codigoDeBarras) {
        if(codigoDeBarras != null && !codigoDeBarras.isEmpty()){
            this.nomeCliente = codigoDeBarras;
        } else {
            System.out.println("Código de Barras inválido!");
        }
    }

    public double getJuros() {
        return this.juros;
    }

    public void setJuros(double juros) {
        if(juros >= 0) {
			this.juros = juros;
		} else {
			System.out.println("Júros inválido!");
		}
    }

    public LocalDate getDataVencimento() {
        return this.dataVencimento;
    }

    public void setDataVencimento(LocalDate dataVencimento) {
        this.dataVencimento = dataVencimento;
    }

    @Override
    public void efetuarPagamento(double valorPago){
        if(codigoDeBarras == null){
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
        System.out.println("Código de Barras: " + this.codigoDeBarras + "\nJúros: " + this.juros + "\nDate de Vencimento: " + this.dataVencimento);
    }
}