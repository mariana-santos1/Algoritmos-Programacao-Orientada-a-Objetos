import java.util.ArrayList;

public class Cliente {
	
	public enum Status {Ativo, Inativo};
	
	private String nome;
	private String cpf;
	private ArrayList<Conta> contas;
	private Status status;
	
	public Cliente(String nome, String cpf) {
		setNome(nome);
		setCpf(cpf);
		this.contas = new ArrayList<> ();
		this.status = Status.Ativo;
	}

	public String getNome() {
		return this.nome;
	}

	public void setNome(String nome) {
		if(nome != null && !nome.isEmpty()){
            this.nome = nome;
        } else {
            throw new IllegalArgumentException("Nome inválido!");
        }
	}

	public String getCpf() {
		return this.cpf;
	}

	public void setCpf(String cpf) {
		if(cpf != null && !cpf.isEmpty()){
			this.cpf = cpf;        
			} else {
            throw new IllegalArgumentException("CPF inválido!");
        }
		
	}

	public ArrayList<Conta> getContas() {
		return this.contas;
	}
	
	public Status getStatus() {
		return status;
	}

	public void setStatus(Status status) {
		if(status != null){
			this.status = status;
		} else {
			throw new IllegalArgumentException("Status inválido!");	
		}
	}
	
	public void addConta(Conta conta){
		if(conta != null && !contas.contains(conta)) {
			contas.add(conta);
		} else {
			throw new IllegalArgumentException("Conta inválido!");
		}
	}
	
	public void cancelarConta(Conta conta){
		if(conta != null && contas.contains(conta)) {
			contas.remove(conta);
			conta.inativar();
		} else {
			throw new IllegalArgumentException("Conta inválida!");
		}
	}
	
	public void inativar() {
		this.status = Status.Inativo;
	}
	
}
