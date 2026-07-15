package GestaoImoveis;

public class Apartamento extends Imovel{
    
    private int andar;
    private boolean temElevador;
    
    public Apartamento(String endereco, double area, double valorBase, int andar, boolean temElevador) {
        super(endereco, area, valorBase);
        this.andar = andar;
        this.temElevador = temElevador;
    }

    public int getAndar() {
        return this.andar;
    }

    public void setAndar(int andar) {
        if(andar > 0){
            this.andar = andar;
        } else {
            System.out.println("Andar inválido!");
        }
    }

    public boolean isTemElevador() {
        return this.temElevador;
    }

    public void setTemElevador(boolean temElevador) {
        this.temElevador = temElevador;
    }

    @Override
    public void calcularValorFinal() {
        double valorFinal = valorBase;
        if(andar > 5 && !temElevador){
            valorFinal -= 0.15*valorBase;
            System.out.println("Valor final: R$" + valorFinal);
        } else {
            System.out.println("Valor final: R$" + valorFinal);
        }
    }

    @Override
    public void exibirDetalhes() {
        super.exibirDetalhes();
        System.out.println("Quantidade de andares: " + this.andar + "\nTem elevador? " + this.temElevador);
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
