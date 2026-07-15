package AulaHeranca;

public abstract class Programador extends Funcionario{

    private String linguagemPrincipal;
    private int projetosEmAndamento;

    public Programador(String nome, String cpf, double salario, String dataAdmissao, String linguagemPrincipal, int projetosEmAndamento) {
        super(nome, cpf, salario, dataAdmissao);
        this.linguagemPrincipal = linguagemPrincipal;
        this.projetosEmAndamento = projetosEmAndamento;
    }

    public String getLinguagemPrincipal() {
        return this.linguagemPrincipal;
    }

    public void setLinguagemPrincipal(String linguagemPrincipal) {
        this.linguagemPrincipal = linguagemPrincipal;
    }

    public int getProjetosEmAndamento() {
        return this.projetosEmAndamento;
    }

    public void setProjetosEmAndamento(int projetosEmAndamento) {
        this.projetosEmAndamento = projetosEmAndamento;
    }

    public void escreverCodigo(){
        System.out.println("Escrevendo código...");
    }

    public void revisarCodigo(){
        System.out.println("Revisando código...");
    }
    
}
