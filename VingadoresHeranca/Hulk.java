package VingadoresHeranca;

public class Hulk extends Vingador{
    
    private double nivelRaiva;
    private boolean emFormaHulk;
    
    public Hulk(String nome, String habilidade, String equipe, double nivelRaiva, boolean emFormaHulk) {
        super(nome, habilidade, equipe);
        this.nivelRaiva = nivelRaiva;
        this.emFormaHulk = emFormaHulk;
    }

    public double getNivelRaiva() {
        return nivelRaiva;
    }

    public void setNivelRaiva(double nivelRaiva) {
        this.nivelRaiva = nivelRaiva;
    }

    public boolean isEmFormaHulk() {
        return emFormaHulk;
    }

    public void setEmFormaHulk(boolean emFormaHulk) {
        this.emFormaHulk = emFormaHulk;
    }

    public void transformar(){
        System.out.println("Hulk transformando");
    }

    public void esmagar(){
        System.out.println("Hulk esmagaaaaa");
    }

    @Override
    public void salvarMundo(){
        System.out.println(this.nome + " está salvando o mundo ficando verde!"); 
    }

}
