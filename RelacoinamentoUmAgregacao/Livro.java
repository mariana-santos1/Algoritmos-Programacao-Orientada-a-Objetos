package RelacoinamentoUmAgregacao;

public class Livro{
	
	private String titulo;
	private Autor[] autores;
	private Editora editora;
	private int ano;
	
	public Livro(String titulo, Autor[] autores, Editora editora, int ano) {
		setTitulo(titulo);
		setEditora(editora);
        this.autores = autores;
		setAno(ano);
	}

	public String getTitulo() {
		return this.titulo;
	}

	public void setTitulo(String titulo) {
		if(titulo != null & !titulo.isEmpty()){
			this.titulo = titulo;
		} else {
			System.out.println("Título inválido!");
		}
	}

	public Autor[] getAutor() {
		return this.autores;
	}

	public void setAutor(Autor[] autor) {
		if(autor != null){
			this.autores = autor;
		} else {
			System.out.println("Autor inválido!");
		}
	}

	public Editora getEditora() {
		return this.editora;
	}

	public void setEditora(Editora editora) {
		if(editora != null){
			this.editora = editora;
		} else {
			System.out.println("Editora inválido!");
		}
	}

	public int getAno() {
		return this.ano;
	}

	public void setAno(int ano) {
		if(ano >= 0){
			this.ano = ano;
		} else {
			System.out.println("Ano inválido!");
		}
	}
	
	public void ExibirInformacoes() {
		
		System.out.println("Nome do livro: " + titulo);
		System.out.println("Nome da editora: " + editora.getNome());
		System.out.println("Ano do livro: " + ano);
		if(this.autores != null){
            for (Autor autor : this.autores) {
                System.out.println("Autor: " + autor.getNome());
            }
        }
	}
	
}
