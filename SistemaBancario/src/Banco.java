import java.util.ArrayList;

public class Banco {
	private String nome;
	private ArrayList<Cliente> clientes;
	private ArrayList<Conta> contas;
	
	public Banco(String nome) {
		setNome(nome);
		this.clientes = new ArrayList<>();
		this.contas = new ArrayList<>();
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

	public ArrayList<Cliente> getClientes() {
		return this.clientes;
	}

	public void setClientes(ArrayList<Cliente> clientes) {
		if(clientes != null) {
			this.clientes = clientes;
		} else {
            throw new IllegalArgumentException("Clientes inválidos!");
		}
	}

	public ArrayList<Conta> getContas() {
		return contas;
	}

	public void setContas(ArrayList<Conta> contas) {
		if(contas != null) {
			this.contas = contas;
		} else {
            throw new IllegalArgumentException("Contas inválidas!");
		}
	}
	
	public void addConta(Conta conta){
		if(conta != null && !contas.contains(conta)) {
			contas.add(conta);
		} else {
			throw new IllegalArgumentException("Conta inválida!");
		}
	}
	
	public void removeConta(Conta conta){
		if(conta != null && contas.contains(conta)) {
			contas.remove(conta);
			conta.inativar();
		} else {
			throw new IllegalArgumentException("Conta inválida!");
		}
	}
	
	public void addCliente(Cliente cliente){
		if(cliente != null && !clientes.contains(cliente)) {
			clientes.add(cliente);
		} else {
			throw new IllegalArgumentException("Cliente inválido!");
		}
	}
	
	public void removeCliente(Cliente cliente){
		if(cliente != null && !clientes.contains(cliente)) {
			clientes.remove(cliente);
			cliente.inativar();
		} else {
			throw new IllegalArgumentException("Cliente inválido!");
		}
	}
	
	public void listarClientes() {
	    System.out.println("---------- Lista de clientes ----------");

	    for (Cliente c : clientes) {
	        System.out.println("Nome: " + c.getNome());

	        if (c.getContas().isEmpty()) {
	            System.out.println("  Nenhuma conta cadastrada.");
	        } else {
	            for (Conta co : c.getContas()) {
	                String tipoConta;

	                if (co instanceof ContaCorrente) {
	                    tipoConta = "Conta Corrente";
	                } else {
	                    tipoConta = "Conta Poupança";
	                } 

	                System.out.println("  Conta: " + co.getNumeroConta() + 
	                                   " | Tipo: " + tipoConta  + 
	                                   " | Status: " + co.getStatus());
	            }
	        }

	        System.out.println("--------------------------------------");
	    }
	}

	public void listarClientesPoupanca(){
		System.out.println("----------Lista de clientes (Poupança) -----------");
		for(Cliente c : clientes){
			for(Conta co : c.getContas())
			if(co instanceof ContaPoupanca) {
				System.out.println("Nome: " + c.getNome()  + 
						" | Conta: " + co.getNumeroConta() + 
                        " | Tipo: Poupança"  + 
                        " | Status: " + co.getStatus());
			}
		}
	}
	
	public void listarClientesCorrente(){
		System.out.println("----------Lista de clientes (Corrente) -----------");
		for(Cliente c : clientes){
			for(Conta co : c.getContas())
			if(co instanceof ContaCorrente) {
				System.out.println("Nome: " + c.getNome()  + 
						" | Conta: " + co.getNumeroConta() + 
                        " | Tipo: Corrente"  + 
                        " | Status: " + co.getStatus());
			}
		}
	}
	
}
