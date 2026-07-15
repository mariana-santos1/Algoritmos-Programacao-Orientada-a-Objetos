public class Pagamento {

    private final int id;
    private double valor;

    public Pagamento(int id, double valor) {
        this.id = id;
        this.valor = valor;
    }

    public int getId() {
        return id;
    }

    public double getValor() {
        return valor;
    }

    public void setValor(double valor) {
        if(valor > 0.0){
            this.valor = valor;
        } else {
            System.err.println("Valor inválido!");
        }
    }
}
