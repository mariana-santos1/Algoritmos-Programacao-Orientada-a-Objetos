package GestaoImoveis;

public abstract class Imovel {
    
    protected String endereco;
    protected double area;
    protected double valorBase;

    public Imovel(String endereco, double area, double valorBase) {
        this.endereco = endereco;
        this.area = area;
        this.valorBase = valorBase;
    }

    public String getEndereco() {
        return this.endereco;
    }

    public void setEndereco(String endereco) {
        if(endereco != null && !endereco.isEmpty()){
            this.endereco = endereco;
        } else {
            System.out.println("Endereço inválido!");
        }
    }

    public double getArea() {
        return this.area;
    }

    public void setArea(double area) {
        if(area > 0){
            this.area = area;
        } else {
            System.out.println("Área inválida!");
        }
    }

    public double getValorBase() {
        return this.valorBase;
    }

    public void setValorBase(double valorBase) {
        if(valorBase > 0){
            this.valorBase = valorBase;
        } else {
            System.out.println("Valor Base inválido!");
        }
    }

    public abstract void calcularValorFinal();

    public void exibirDetalhes(){
        System.out.println("- Detalhes do Imóvel -");
        System.out.println("Endereço: " + this.endereco + "\nÀrea: " + this.area + " m2");
    }

    public void exibirDetalhes(boolean detalhesCompletos){
        exibirDetalhes();
        if(detalhesCompletos){
            System.out.println("Valor base: R$" + this.valorBase);
        }
    }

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
