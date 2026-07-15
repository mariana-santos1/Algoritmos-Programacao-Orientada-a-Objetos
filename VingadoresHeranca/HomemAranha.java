package VingadoresHeranca;

public class HomemAranha extends Vingador{
    
    private String traje;
    private int quantidadeDeTeia;
    
    public HomemAranha(String nome, String habilidade, String equipe, String traje, int quantidadeDeTeia) {
        super(nome, habilidade, equipe);
        this.traje = traje;
        this.quantidadeDeTeia = quantidadeDeTeia;
    }

    public String getTraje() {
        return traje;
    }

    public void setTraje(String traje) {
        this.traje = traje;
    }

    public int getQuantidadeDeTeia() {
        return quantidadeDeTeia;
    }

    public void setQuantidadeDeTeia(int quantidadeDeTeia) {
        this.quantidadeDeTeia = quantidadeDeTeia;
    }

    public void balancarEntrePredios(){
        System.out.println("Balançando entreprédios");
    }

    public void lutarContraVilao(){
        System.out.println("Lutando contra vilão");
    }

    @Override
    public void salvarMundo(){
        System.out.println("Salvando o mundo jogando teia!");
    }
}
