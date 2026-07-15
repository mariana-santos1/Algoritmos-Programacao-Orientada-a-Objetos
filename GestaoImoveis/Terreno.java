package GestaoImoveis;

public class Terreno extends Imovel{
    
    private boolean permiteConstruir;

    public Terreno(String endereco, double area, double valorBase, boolean permiteConstruir) {
        super(endereco, area, valorBase);
        this.permiteConstruir = permiteConstruir;
    }

    public boolean isPermiteConstruir() {
        return this.permiteConstruir;
    }

    public void setPermiteConstruir(boolean permiteConstruir) {
        this.permiteConstruir = permiteConstruir;
    }

    @Override
    public void calcularValorFinal() {
        double valorFinal = valorBase;
        if(!permiteConstruir){
            valorFinal -= 0.20*valorBase;
            System.out.println("Valor final: R$" + valorFinal);
        } else {
            System.out.println("Valor final: R$" + valorFinal);
        }
    }

    @Override
    public void exibirDetalhes() {
        super.exibirDetalhes();
        System.out.println("Permite construir? " + this.permiteConstruir);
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
