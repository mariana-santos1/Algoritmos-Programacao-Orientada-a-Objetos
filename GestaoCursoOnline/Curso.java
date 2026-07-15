package GestaoCursoOnline;

public abstract class Curso {
    
    protected String titulo;
    protected String instrutor;
    protected int cargaHoraria;
    protected double precoPorHora;
    
    public Curso(String titulo, String instrutor, int cargaHoraria, double precoPorHora) {
        this.titulo = titulo;
        this.instrutor = instrutor;
        this.cargaHoraria = cargaHoraria;
        this.precoPorHora = precoPorHora;
    }

    public String getTitulo() {
        return this.titulo;
    }

    public void setTitulo(String titulo) {
        if(titulo != null && !titulo.isEmpty()){
            this.titulo = titulo;
        } else {
            System.err.println("Título inválido!");
        }
    }

    public String getInstrutor() {
        return this.instrutor;
    }

    public void setInstrutor(String instrutor) {
        if(instrutor != null && !instrutor.isEmpty()){
            this.instrutor = instrutor;
        } else {
            System.err.println("Instrutor inválido!");
        }
    }

    public int getCargaHoraria() {
        return this.cargaHoraria;
    }

    public void setCargaHoraria(int cargaHoraria) {
        if(cargaHoraria > 0){
            this.cargaHoraria = cargaHoraria;
        } else {
            System.err.println("Carga Horária inválida!");
        }
    }

    public double getPrecoPorHora() {
        return this.precoPorHora;
    }

    public void setPrecoPorHora(double precoPorHora) {
        if(precoPorHora > 0.0){
            this.precoPorHora = precoPorHora;
        } else {
            System.err.println("Preço por hora inválida!");
        }
    }

    public String toString(){
        return "Título: " + this.titulo + "\nInstrutor: " + this.instrutor + "\nCarga Horária: " + this.cargaHoraria + " horas\nPreço por hora: R$ " + this.precoPorHora;
    }

    public void mostarDados(){
        System.out.println(toString());
    }

    public void calcularCusto(){
        System.out.println("Custo total = R$ " + this.cargaHoraria*this.precoPorHora);
    }

    public void gerarRelatorio(){
        System.out.println(" - RELATÓRIO - ");
        mostarDados();
        calcularCusto();
    }
}
