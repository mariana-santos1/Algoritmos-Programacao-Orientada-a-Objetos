package GestaoCursoOnline;

public class CursoDeProgramacao extends Curso{
    
    private String linguagem;

    public CursoDeProgramacao(String titulo, String instrutor, int cargaHoraria, double precoPorHora, String linguagem) {
        super(titulo, instrutor, cargaHoraria, precoPorHora);
        this.linguagem = linguagem;
    }

    public String getLinguagem() {
        return this.linguagem;
    }

    public void setLinguagem(String linguagem) {
        if(linguagem != null && !linguagem.isEmpty()){
            this.instrutor = linguagem;
        } else {
            System.err.println("Linguagem inválida!");
        }
    }

    @Override
    public String toString() {
        return super.toString();
    }

    @Override
    public void mostarDados() {
        System.out.println(toString());
        System.out.println("Linguagem: " + this.linguagem);
    }

    @Override
    public void calcularCusto() {
        if(cargaHoraria > 50){
            double custo = this.cargaHoraria*this.precoPorHora;
            double desconto = 0.1*custo;
            System.out.println("Custo total = R$" + (custo - desconto) + " (Com desconto de 10%)");
            System.out.println("Custo sem desconto: R$ " + custo);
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
