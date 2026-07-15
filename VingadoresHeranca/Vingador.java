package VingadoresHeranca;

public abstract class Vingador {
    
    protected String nome;
    protected String habilidade;
    protected String equipe;

    public Vingador(String nome, String habilidade, String equipe) {
        this.nome = nome;
        this.habilidade = habilidade;
        this.equipe = equipe;
    }


    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getHabilidade() {
        return habilidade;
    }

    public void setHabilidade(String habilidade) {
        this.habilidade = habilidade;
    }

    public String getEquipe() {
        return equipe;
    }

    public void setEquipe(String equipe) {
        this.equipe = equipe;
    }

    public void salvarMundo(){
        System.out.println(this.nome + " está salvando o mundo com sua habilidade: " + this.habilidade);
    }

    public void apresentarEquipe(){
        System.out.println(this.nome + "faz parte da equipe: " + this.equipe);
    }
}
