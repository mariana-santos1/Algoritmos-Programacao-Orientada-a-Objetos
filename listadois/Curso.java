package listadois; 

public class Curso {
    
    private String nome;
    private String codigo;
    private int duracao;
    private String ementa;
    private boolean ativo;

    public Curso(String nome, String codigo, int duracao, String ementa) {
        this.nome = nome;
        this.codigo = codigo;
        this.duracao = duracao;
        this.ementa = ementa;
        this.ativo = false;
    }

    public String getNome(){
        return nome;
    }

    public void setNome(String nome){
        if(nome != null && !nome.isEmpty()){
            this.nome = nome;
        } else {
            System.err.println("Nome inválido!");
        }
    }

    public String getCodigo(){
        return codigo;
    }

    public void setCodigo(String codigo){
        if(codigo != null && !codigo.isEmpty()){
            this.codigo = codigo;
        } else {
            System.err.println("Código inválido!");
        }
    }

    public int getDuracao(){
        return duracao;
    }

    public void setDuracao(int duracao){
        if(duracao > 0){
            this.duracao = duracao;
        } else {
            System.err.println("Duração inválida!");
        }
    }

    public String getEmenta(){
        return ementa;
    }

    public void setEmenta(String ementa){
        if(ementa != null && !ementa.isEmpty()){
            this.ementa = ementa;
        } else {
            System.err.println("Ementa inválida!");
        }
    }

    public boolean isAtivo() {
        return ativo;
    } 

    public void ativar() {
        if (!ativo) {
            this.ativo = true;
            System.out.println("Curso ativado!");
        } else {
            System.err.println("Curso já ativo!");
        }
    }

    public void desativar() {
        if (ativo) {
            this.ativo = false;
            System.out.println("Curso desativado!");
        } else {
            System.err.println("Curso já desativo!");
        }
    }
}
