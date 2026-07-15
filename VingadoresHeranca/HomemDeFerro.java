package VingadoresHeranca;

public class HomemDeFerro extends Vingador{
    
    private String armadura;
    private double nivelEnergia;

    public HomemDeFerro(String nome, String habilidade, String equipe, String armadura, double nivelEnergia) {
        super(nome, habilidade, equipe);
        this.armadura = armadura;
        this.nivelEnergia = nivelEnergia;
    }

    public String getArmadura() {
        return armadura;
    }

    public void setArmadura(String armadura) {
        this.armadura = armadura;
    }

    public double getNivelEnergia() {
        return nivelEnergia;
    }

    public void setNivelEnergia(double nivelEnergia) {
        this.nivelEnergia = nivelEnergia;
    }

    public void voar(){
        System.out.println("Homem de Ferro voando");
    }

    public void atacar(){
        System.out.println("Homem de Ferro atacando");
    }

    public void recarregar(){
        System.out.println("Homem de Ferro recarregando");
    }

    @Override
    public void salvarMundo(){
        System.out.println(this.nome + " está usando sua armadura " + this.armadura + " para salvar o mundo!"); //this.nome não precisa de super, pois o atributo nome é protected, não private
    }

    @Override
    public void apresentarEquipe(){
        System.out.println(this.nome + "faz parte da equipe: " + this.equipe);
    }

    @Override
    public String toString(){
        return "Homem de Ferro - Nome: " + this.nome + ", Habilidade: " + this.habilidade + ", Armadura: " + this.armadura;
    }
}
