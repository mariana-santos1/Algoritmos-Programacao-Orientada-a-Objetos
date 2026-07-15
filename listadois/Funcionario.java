package listadois;

public class Funcionario {

    private String nome;
    private String cargo;
    private double salario;
    private String dataAdmissao;
    private boolean ativo;

    public Funcionario(String nome, String cargo, double salario, String dataAdmissao) {
        this.nome = nome;
        this.cargo = cargo;
        this.salario = salario;
        this.dataAdmissao = dataAdmissao;
        this.ativo = true;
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

    public String getCargo(){
        return cargo;
    }

    public void setCargo(String cargo){
        if(cargo != null && !cargo.isEmpty()){
            this.cargo = cargo;
        } else {
            System.err.println("Cargo inválido!");
        }
    }

    public double getSalario(){
        return salario;
    }

    public void setSalario(double salario){
        if(salario > 0){
            this.salario = salario;
        } else {
            System.err.println("Salário inválido!");
        }
    }

    public String getDataAdmissao(){
        return dataAdmissao;
    }

    public void setDataAdmissao(String dataAdmissao){
        if(dataAdmissao != null && !dataAdmissao.isEmpty()){
            this.dataAdmissao = dataAdmissao;
        } else {
            System.err.println("Data inválida!");
        }
    }

    public boolean isAtivo() {
        return ativo;
    }

    public void demitir() {
        if (ativo) {
            this.ativo = false;
            System.out.println("Funcionário demitido!");
        } else {
            System.err.println("Funcionário já demitido!");
        }
    }

    public void promover(String novoCargo, double aumento) {
        if(ativo) {
            this.cargo = novoCargo;
            this.salario += aumento;
            System.out.println("Funcionário promovido!");
        } else {                
            System.err.println("Funcionário não admitido!");
        }
    }
}