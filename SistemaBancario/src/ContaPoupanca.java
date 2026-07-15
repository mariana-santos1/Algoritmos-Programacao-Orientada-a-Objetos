public class ContaPoupanca extends Conta {

	private double taxaJuros;

	public ContaPoupanca(String numeroConta, double saldo, Cliente cliente, double taxaJuros) {
		super(numeroConta, saldo, cliente);
		this.taxaJuros = taxaJuros;
	}

	public double getTaxaJuros() {
		return taxaJuros;
	}

	public void setTaxaJuros(double taxaJuros) {
		if(taxaJuros > 0) {
			this.taxaJuros = taxaJuros;
		} else {
			throw new IllegalArgumentException("Taxa de juros inválida.");	
		}
	}
	
	public void calcularRendimento() {
		 if (status != Status.Ativa) {
		        throw new IllegalArgumentException("Conta inativa. Não é possível calcular rendimento.");
		    }
 
		 if (taxaJuros <= 0) {
		        throw new IllegalArgumentException("A taxa de juros deve ser positiva.");
		    }
		
		double rendimento = saldo * taxaJuros;
		saldo += rendimento;
		System.out.println("Rendimento total de: " + rendimento + "\nSaldo total: " + saldo);
	}
	
	public double simularRendimento() {
	    return saldo * taxaJuros;
	}

	
	
	
	
}
