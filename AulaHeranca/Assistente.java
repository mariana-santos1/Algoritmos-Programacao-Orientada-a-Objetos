package AulaHeranca;

// É preciso implementar os métodos abstratos da superclasse, a menos que a classe também seja abstrata
public class Assistente extends Funcionario{
    
    private String setor;
    private int cargaHorariaSemanal;

    public Assistente(String nome, String cpf, double salario, String dataAdmissao, String setor, int cargaHorariaSemanal) {
        super(nome, cpf, salario, dataAdmissao);
        this.setor = setor;
        this.cargaHorariaSemanal = cargaHorariaSemanal;
    }

    public String getSetor() {
        return setor;
    }

    public void setSetor(String setor) {
        this.setor = setor;
    }

    public int getCargaHorariaSemanal() {
        return cargaHorariaSemanal;
    }

    public void setCargaHorariaSemanal(int cargaHorariaSemanal) {
        this.cargaHorariaSemanal = cargaHorariaSemanal;
    }

    @Override
    public double calcularSalario(){
        return super.getSalario() * (this.cargaHorariaSemanal/40);
    }

    public void atenderChamadas(){
        System.out.println("Atendendo chamada no setor: " + this.setor);
    }
    
}
