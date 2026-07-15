package GestaoCursoOnline;

public class CursoDeDesign extends Curso{
    
    private String ferramenta;

    public CursoDeDesign(String titulo, String instrutor, int cargaHoraria, double precoPorHora, String ferramenta) {
        super(titulo, instrutor, cargaHoraria, precoPorHora);
        this.ferramenta = ferramenta;
    }

    public String getFerramenta() {
        return this.ferramenta;
    }

    public void setFerramenta(String ferramenta) {
        if(ferramenta != null && !ferramenta.isEmpty()){
            this.instrutor = ferramenta;
        } else {
            System.err.println("Ferramenta inválida!");
        }
    }

    @Override
    public String toString() {
        return super.toString();
    }

    @Override
    public void mostarDados() {
        System.out.println(toString());
        System.out.println("Ferramenta: " + this.ferramenta);
    }

    @Override
    public void calcularCusto() {
        if(cargaHoraria < 20){
            double custo = this.cargaHoraria*this.precoPorHora;
            double acrescimo = 0.05*custo;
            System.out.println("Custo total = R$" + (custo + acrescimo) + " (Com acrescimo de 5%)");
            System.out.println("Custo sem acrescimo: R$ " + custo);
        } else {
            super.calcularCusto();
        }
    }

    @Override
    public void gerarRelatorio() {
        System.out.println("\n - RELATÓRIO - ");
        mostarDados();
        calcularCusto();
    }
}
