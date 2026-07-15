package GestaoImoveis;

public class Casa extends Imovel{
    
    private boolean temQuintal;

    public Casa(String endereco, double area, double valorBase, boolean temQuintal) {
        super(endereco, area, valorBase);
        this.temQuintal = temQuintal;
    }

    public boolean isTemQuintal() {
        return temQuintal;
    }

    public void setTemQuintal(boolean temQuintal) {
        this.temQuintal = temQuintal;
    }

    @Override
    public void calcularValorFinal() {
        double valorFinal = valorBase;
        if(temQuintal){
            valorFinal += 0.10*valorBase;
            System.out.println("Valor final: R$" + valorFinal);
        } else {
            System.out.println("Valor final: R$" + valorFinal);
        }
    }

    @Override
    public void exibirDetalhes(){
        super.exibirDetalhes();
        System.out.println("Tem quintal? " + this.temQuintal);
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
