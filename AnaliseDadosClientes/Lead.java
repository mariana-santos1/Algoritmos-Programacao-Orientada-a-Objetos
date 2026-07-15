package AnaliseDadosClientes;

public class Lead extends Cliente{
    
    private int interacoes;

    public Lead(String nome, String email, int tempoRelacionamento, double pontuacaoBase, int interacoes) {
        super(nome, email, tempoRelacionamento, pontuacaoBase);
        this.interacoes = interacoes;
    }

    public int getInteracoes() {
        return this.interacoes;
    }

    public void setInteracoes(int interacoes) {
        if(interacoes >= 0){
            this.interacoes = interacoes;
        } else {
            System.out.println("Quantidade de interações inválida!");
        }
    }

    @Override
    public double calcularScoreFinal() {
        if(this.interacoes < 3){
            return (pontuacaoBase += pontuacaoBase*0.20);
        } else {
            return pontuacaoBase;
        }
    }

    @Override
    public void exibirInformações() {
        System.out.println("- Informações De Cliente Lead -");
        super.exibirInformações();
        System.out.println("Quantidade de Interações: " + this.interacoes);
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
