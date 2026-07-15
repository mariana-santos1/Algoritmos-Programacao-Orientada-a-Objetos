package GerenciamentoVendas;

public abstract class Veiculo {
    
    protected String modelo;
    protected String placa;
    protected int ano;
    protected double precoDiaria;

    public Veiculo(String modelo, String placa, int ano, double precoDiaria) {
        this.modelo = modelo;
        this.placa = placa;
        this.ano = ano;
        this.precoDiaria = precoDiaria;
    }

    public String getModelo() {
        return this.modelo;
    }

    public void setModelo(String modelo) {
        if(modelo != null & !modelo.isEmpty()){
            this.modelo = modelo;
        } else {
            System.err.println("Modelo inválido!");
        }
    }

    public String getPlaca() {
        return this.placa;
    }

    public void setPlaca(String placa) {
        if(placa != null & !placa.isEmpty()){
            this.placa = placa;
        } else {
            System.err.println("Placa inválida!");
        }
    }

    public int getAno() {
        return this.ano;
    }

    public void setAno(int ano) {
        if(ano > 0){
            this.ano = ano;
        } else {
            System.err.println("Ano inválido!");
        }
    }

    public double getPrecoDiaria() {
        return this.precoDiaria;
    }

    public void setPrecoDiaria(double precoDiaria) {
        if(precoDiaria > 0.0){
            this.precoDiaria = precoDiaria;
        } else {
            System.err.println("Preço da diária inválido!");
        }
    }

    public void mostrarDados(){
        System.out.println("Modelo: " + this.modelo);
        System.out.println("Placa: " + this.placa);
        System.out.println("Ano: " + this.ano);
        System.out.println("Preço da diária: " + this.precoDiaria);
    }

    public double calcularCusto(int dias){
        return precoDiaria*dias;
    }
}
