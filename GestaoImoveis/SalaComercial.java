package GestaoImoveis;

public class SalaComercial extends Imovel{
    
    private boolean temEstacionamento;

    public SalaComercial(String endereco, double area, double valorBase, boolean temEstacionamento) {
        super(endereco, area, valorBase);
        this.temEstacionamento = temEstacionamento;
    }

    public boolean isTemEstacionamento() {
        return this.temEstacionamento;
    }

    public void setTemEstacionamento(boolean temEstacionamento) {
        this.temEstacionamento = temEstacionamento;
    }

    @Override
    public void calcularValorFinal() {
        double valorFinal = valorBase;
        if(temEstacionamento){
            valorFinal += 0.05*valorBase;
            System.out.println("Valor final: R$" + valorFinal);
        } else {
            System.out.println("Valor final: R$" + valorFinal);
        }
    }

    @Override
    public void exibirDetalhes() {
        super.exibirDetalhes();
        System.out.println("Tem estacionamento? " + this.temEstacionamento);
    }

    @Override
    public void exibirDetalhes(boolean detalhesCompletos){
        exibirDetalhes();
        if(detalhesCompletos){
            System.out.println("Valor base: R$" + this.valorBase);
        }
    }

    @Override
    public void exibirDetalhes(boolean detalhesCompletos, boolean incluirValorFinal){
        if(detalhesCompletos){
            exibirDetalhes(detalhesCompletos);
            if(incluirValorFinal){
                calcularValorFinal();
            }
        } else {
            exibirDetalhes();
            if(incluirValorFinal){
                calcularValorFinal();
            }
        }
    }
}
