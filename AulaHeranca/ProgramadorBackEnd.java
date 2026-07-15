package AulaHeranca;

public class ProgramadorBackEnd extends Programador{
    
    private String bancoDeDadosPrincipal;
    private int servicosGerenciados;

    public ProgramadorBackEnd(String nome, String cpf, double salario, String dataAdmissao, String linguagemPrincipal, int projetosEmAndamento, String bancoDeDadosPrincipal, int servicosGerenciados) {
        super(nome, cpf, salario, dataAdmissao, linguagemPrincipal, projetosEmAndamento);
        this.bancoDeDadosPrincipal = bancoDeDadosPrincipal;
        this.servicosGerenciados = servicosGerenciados;
    }

    public String getBancoDeDadosPrincipal() {
        return this.bancoDeDadosPrincipal;
    }

    public void setBancoDeDadosPrincipal(String bancoDeDadosPrincipal) {
        this.bancoDeDadosPrincipal = bancoDeDadosPrincipal;
    }

    public int getServicosGerenciados() {
        return this.servicosGerenciados;
    }

    public void setServicosGerenciados(int servicosGerenciados) {
        this.servicosGerenciados = servicosGerenciados;
    }

    public void criarApi(){
        System.out.println("Criando Api...");
    }

}
