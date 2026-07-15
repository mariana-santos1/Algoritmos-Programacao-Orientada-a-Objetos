package RelacoinamentoUmAgregacao;

public class Autor{
	
	private String nome;
	private String nacionalidade;
	
	public Autor(String nome, String nacionalidade) {
		setNome(nome);
		setNacionalidade(nacionalidade);
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		if(nome != null & !nome.isEmpty()){
			this.nome = nome;
		} else {
			System.out.println("Nome inválido!");
		}
	}

	public String getNacionalidade() {
		return nacionalidade;
	}

	public void setNacionalidade(String nacionalidade) {
		if(nacionalidade != null & !nacionalidade.isEmpty()){
			this.nacionalidade = nacionalidade;
		} else {
			System.out.println("Nacionalidade inválida!");
		}
	}
	
	public void ExibirAutor(){
		System.out.println("Nome do autor: " + nome);
		System.out.println("Nacionalidade do autor: " + nacionalidade);

	}
	
}
