import java.time.LocalDate;

public abstract class Conta implements Transacao {
	
	public enum Status{Ativa, Inativa};
	
	protected String numeroConta;
	protected double saldo;
	protected Cliente cliente;
	protected LocalDate dataAbertura;
	protected Status status;
	
	public Conta(String numeroConta, double saldo, Cliente cliente) {
		setNumeroConta(numeroConta);
		setSaldo(saldo);
		setCliente(cliente);
		this.dataAbertura = LocalDate.now();
		this.status = Status.Ativa;
	}

	public String getNumeroConta() {
		return numeroConta;
	}

	public void setNumeroConta(String numeroConta) {
		if(numeroConta != null && !numeroConta.isEmpty()) {
			this.numeroConta = numeroConta;
		} else {
			throw new IllegalArgumentException("Número da conta inválido!");
		}
	}

	public double getSaldo() {
		return saldo;
	}

	public void setSaldo(double saldo) {
		if(saldo >= 0) {
			this.saldo = saldo;
		} else {
			throw new IllegalArgumentException("Saldo inválido!");
		}
	}

	public Cliente getCliente() {
		return cliente;
	}

	public void setCliente(Cliente cliente) {
		if(cliente != null) {
			this.cliente = cliente;
		} else {
			throw new IllegalArgumentException("Cliente inválido!");
		}
		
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

	public String toString() {
		return "Conta nº: " + numeroConta + " | Saldo: " + saldo + " | Titular: " +  cliente.getNome() + " | Data de abertura: " + dataAbertura + " | Status: " + status;
	}

	public void exibirInformacoes() {
		System.out.println("----------Informações da conta---------");
		System.out.println(toString());
	}
	
	public void inativar(){
        this.status = Status.Inativa;
	}
	
	@Override
	public void depositar(double valor){
		if(status != Status.Ativa) {
			throw new IllegalArgumentException("Conta inativa. Depósito não permitido.");	
		}
		
		if(valor <= 0) {
			throw new IllegalArgumentException("Valor do depósito deve ser positivo.");
		}
		
		this.saldo += valor;
		System.out.println("Depósito de R$" + valor + " realizado!");
	}
	
	@Override
	public void sacar(double valor){
		if(status != Status.Ativa) {
			throw new IllegalArgumentException("Conta inativa. Depósito não permitido.");	
		}
		
		if(valor <= 0) {
			throw new IllegalArgumentException("Valor do depósito deve ser positivo.");
		}
		
		if(valor > saldo) {
	        throw new IllegalArgumentException("Saldo insuficiente.");

		}
		
		this.saldo -= valor;
		System.out.println("Saque de R$" + valor + " realizado!");
	}
	
	@Override
	public void transferir(Conta destino, double valor){
		if(status != Status.Ativa) {
			throw new IllegalArgumentException("Conta inativa. Depósito não permitido.");	
		}
		
		if(valor <= 0) {
			throw new IllegalArgumentException("Valor do depósito deve ser positivo.");
		}
		
		if(destino == null) {
	        throw new IllegalArgumentException("Conta de destino inválida.");
		}
		
		if(valor > saldo) {
	        throw new IllegalArgumentException("Saldo insuficiente.");

		}
		
		this.saldo -= valor;
		destino.saldo += valor;
		System.out.println("Transferência de R$" + valor + " para a conta:" + destino.numeroConta + " realizado com sucesso!");
		
	}
	
}
