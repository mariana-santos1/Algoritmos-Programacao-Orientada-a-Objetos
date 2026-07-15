package GerenciamentoVendas;

public final class Carro extends Veiculo{
    
    private int numeroDePortas;

    public Carro(String modelo, String placa, int ano, double precoDiaria, int numeroDePortas) {
        super(modelo, placa, ano, precoDiaria);
        setNumeroDePortas(numeroDePortas);
    }

    public int getNumeroDePortas() {
        return this.numeroDePortas;
    }

    public void setNumeroDePortas(int numeroDePortas) {
        if(numeroDePortas > 0 & numeroDePortas <= 4){
            this.numeroDePortas = numeroDePortas;
        } else {
            System.err.println("Número de portas inválido!");
        }
    }

    @Override
    public final void mostrarDados(){
        super.mostrarDados();
        System.out.println("Número de portas: " + this.numeroDePortas);
    }

    @Override
    public final double calcularCusto(int dias){
        double valor = super.getPrecoDiaria()*dias;
        double desconto = 0.05*valor;

        if(dias > 10){
            return valor - desconto;
        } else {
            return valor;
        }
    }
}
