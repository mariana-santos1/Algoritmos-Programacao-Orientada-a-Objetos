package AulaHeranca;

public class ProgramadorFrontEnd extends Programador{
    
    private String bibliotecaPreferida;
    private String[] frameworksDominados;

    public ProgramadorFrontEnd(String nome, String cpf, double salario, String dataAdmissao, String linguagemPrincipal, int projetosEmAndamento, String bibliotecaPreferida, String[] frameworksDominados) {
        super(nome, cpf, salario, dataAdmissao, linguagemPrincipal, projetosEmAndamento);
        this.bibliotecaPreferida = bibliotecaPreferida;
        this.frameworksDominados = frameworksDominados;
    }

    public String getBibliotecaPreferida() {
        return this.bibliotecaPreferida;
    }

    public void setBibliotecaPreferida(String bibliotecaPreferida) {
        this.bibliotecaPreferida = bibliotecaPreferida;
    }

    public String[] getFrameworksDominados() {
        return this.frameworksDominados;
    }

    public void setFrameworksDominados(String[] frameworksDominados) {
        this.frameworksDominados = frameworksDominados;
    }

    public void criarInterfaceUsuario(){
        System.out.println("Criando interface usuário...");
    }
    
}
