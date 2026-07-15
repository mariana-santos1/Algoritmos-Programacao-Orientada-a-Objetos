package AulaHeranca;

public class Main {
    
    public static void main(String[] args) {
        
        Gerente gerente = new Gerente("Ana", "123.456.789-01", 7000.0, "01/01/2025", "TI", 1000.0);
        System.out.println("Gerente: " + gerente.getNome());
        System.out.println("Salário: R$" + gerente.getSalario());

        Assistente assistente = new Assistente("Maria", "098.765.432-10", 1500.0, "01/01/2025", "TI", 40);
        System.out.println("Assistente: " + assistente.getNome());
        System.out.println("Salário: R$" + assistente.getSalario());

        String[] frameworks = {"frameworkUm", "frameworkDois"};

        ProgramadorFrontEnd programadorFrontEnd = new ProgramadorFrontEnd("João", "345.678.901-23", 5000.0, "01/01/2025", "LinguagemUm", 2, "BibliotecaUm", frameworks);

        ProgramadorBackEnd programadorBackEnd = new ProgramadorBackEnd("José", "456.789.012-34", 5000.0, "01/01/2025", "LinguagemDois", 3, "BancoUm", 2);

        programadorFrontEnd.criarInterfaceUsuario();

        programadorBackEnd.criarApi();
        //classe abstrata, não instancia. Deve servir apenas como molde para as classes que implementam. Se for implementar, precisa dos métodos abstratos 
        //Funcionario funcionario = new Funcionario("Karlos", "234.567.890-12", 1500.0, "01/01/2024") {} //implementa todos os métodos abstratos;
    }
}
