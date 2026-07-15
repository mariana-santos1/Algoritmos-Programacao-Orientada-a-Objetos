package RelacoinamentoUmAgregacao;

public class Editora{
	
	private String nome;
	private String localizacao;
	
	public Editora(String nome, String localizacao) {
		setNome(nome);
		setLocalizacao(localizacao);
	}

	public String getNome() {
		return this.nome;
	}

	public void setNome(String nome) {
		if(nome != null & !nome.isEmpty()){
			this.nome = nome;
		} else {
			System.out.println("Nome inválido!");
		}
	}

	public String getLocalizacao() {
		return this.localizacao;
	}

	public void setLocalizacao(String localizacao) {
		if(localizacao != null & !localizacao.isEmpty()){
			this.localizacao = localizacao;
		} else {
			System.out.println("Localização inválida!");
		}
	}
	
	public void ExibirEditora() {
		System.out.println("Nome da editora: " + nome);
		System.out.println("Localização da editora: " + localizacao);
	}
	
}