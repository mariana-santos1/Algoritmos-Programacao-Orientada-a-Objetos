public class ContaCorrente extends Conta {
	private double limiteSaque;

	public ContaCorrente(String numeroConta, double saldo, Cliente cliente, double limiteSaque) {
		super(numeroConta, saldo, cliente);
		this.limiteSaque = limiteSaque;
	}
	
	
	
	public double getLimiteSaque() {
		return limiteSaque;
	}



	public void setLimiteSaque(double limiteSaque){
		if(limiteSaque > 0) {
			this.limiteSaque = limiteSaque;
		} else {
			throw new IllegalArgumentException("Limite inválido.");	
		}
	}



	@Override
	public void sacar(double valor){
		if(status != Status.Ativa) {
			throw new IllegalArgumentException("Conta inativa. Depósito não permitido.");	
		}
		
		if(valor <= 0) {
			throw new IllegalArgumentException("Valor do depósito deve ser positivo.");
		}
		
		if(valor > saldo + limiteSaque){
			throw new IllegalArgumentException("Limite excedido.");
		}
		
		saldo -= valor;
		System.out.println("Saque de R$" + valor + " realizado!");
	}
	
	
}
