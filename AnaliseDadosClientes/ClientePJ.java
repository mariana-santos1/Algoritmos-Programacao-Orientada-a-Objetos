package AnaliseDadosClientes;

public class ClientePJ extends Cliente{
    
    private double faturamentoMensal;

    public ClientePJ(String nome, String email, int tempoRelacionamento, double pontuacaoBase,
            double faturamentoMensal) {
        super(nome, email, tempoRelacionamento, pontuacaoBase);
        this.faturamentoMensal = faturamentoMensal;
    }

    public double getFaturamentoMensal() {
        return this.faturamentoMensal;
    }

    public void setFaturamentoMensal(double faturamentoMensal) {
        if(faturamentoMensal > 0){
            this.faturamentoMensal = faturamentoMensal;
        } else {
            System.out.println("Pontuação Base inválida!");
        }
    }

    @Override
    public double calcularScoreFinal() {
        if(this.faturamentoMensal > 50000.00){
            return (pontuacaoBase += pontuacaoBase*0.15);
        } else {
            return pontuacaoBase;
        }
    }

    @Override
    public void exibirInformações() {
        System.out.println("- Informações De Cliente PJ -");
        super.exibirInformações();
        System.out.println("Faturamento Mensal: " + this.faturamentoMensal);
    }

    @Override
    public void exibirInformações(boolean detalhesCompletos){
        exibirInformações();
        if(detalhesCompletos){
            System.out.println("Tempo de Relacionamento: " + this.tempoRelacionamento + "\nPontuação Base: " + this.pontuacaoBase);
        }
    }

    @Override
    public void exibirInformações(boolean detalhesCompletos, boolean incluirScoreFinal){
        if(detalhesCompletos){
            exibirInformações(detalhesCompletos);
            if(incluirScoreFinal){
                System.out.println("Score Final: " + calcularScoreFinal());
            }
        } else {
            exibirInformações();
            if(incluirScoreFinal){
                System.out.println("Score Final: " + calcularScoreFinal());
            }
        }
    }

    
    
}
