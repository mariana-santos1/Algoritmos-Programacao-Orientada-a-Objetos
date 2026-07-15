package GestaoCursoOnline;

public class Main {
    
    public static void main(String[] args) {
        
        Curso programacao = new CursoDeProgramacao("Introdução ao Java", "Karlos", 60, 50.00, "Java");

        Curso design = new CursoDeDesign("Introdução ao Design Gráfico", "Karlos", 10, 50, "Photoshop");

        System.out.println("\n -- PROGRAMAÇÃO -- ");
        System.out.println("\n - DADOS - ");
        programacao.mostarDados();

        System.out.println("\n - CUSTO - ");
        programacao.calcularCusto();

        programacao.gerarRelatorio();

        System.out.println("\n -- DESIGN -- ");
        System.out.println("\n - DADOS - ");
        design.mostarDados();

        System.out.println("\n - CUSTO - ");
        design.calcularCusto();

        design.gerarRelatorio();

    }
}
