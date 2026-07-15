package AnaliseDadosClientes;

public class ClientePremium extends Cliente{
    
    private double valorContratos;

    public ClientePremium(String nome, String email, int tempoRelacionamento, double pontuacaoBase,
            double valorContratos) {
        super(nome, email, tempoRelacionamento, pontuacaoBase);
        this.valorContratos = valorContratos;
    }

    public double getValorContratos() {
        return this.valorContratos;
    }

    public void setValorContratos(double valorContratos) {
        if(valorContratos > 0){
            this.valorContratos = valorContratos;
        } else {
            System.out.println("Valor Total dos Contratos inválido!");
        }
    }

    @Override
    public double calcularScoreFinal() {
        if(this.valorContratos > 100000.00){
            return (pontuacaoBase += pontuacaoBase*0.25);
        } else {
            return pontuacaoBase;
        }
    }

    @Override
    public void exibirInformações() {
        System.out.println("- Informações De Cliente Premium -");
        super.exibirInformações();
        System.out.println("Valor Total dos Contratos: " + this.valorContratos);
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
