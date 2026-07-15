package GerenciamentoVendas;

public final class Motocicleta extends Veiculo{
    
    private String tipoDeCombustivel;

    public Motocicleta(String modelo, String placa, int ano, double precoDiaria, String tipoDeCombustivel) {
        super(modelo, placa, ano, precoDiaria);
        setTipoDeCombustivel(tipoDeCombustivel);
    }

    public String getTipoDeCombustivel() {
        return this.tipoDeCombustivel;
    }

    public void setTipoDeCombustivel(String tipoDeCombustivel) {
        if(tipoDeCombustivel != null & !tipoDeCombustivel.isEmpty()){
            this.tipoDeCombustivel = tipoDeCombustivel;
        } else {
            System.err.println("Tipo de combustível inválido!");
        }
    }

    @Override
    public final void mostrarDados(){
        super.mostrarDados();
        System.out.println("Tipo de combustível: " + this.tipoDeCombustivel);
    }

    @Override
    public final double calcularCusto(int dias){
        double valor = super.getPrecoDiaria()*dias;
        double desconto = 0.03*valor;

        if(dias > 5){
            return valor - desconto;
        } else {
            return valor;
        }
    }
}
