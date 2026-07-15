package listadois;

public class Executavel {
    
    public static void main(String[] args) {
        
        Livro livroUm = new Livro("O pequeno príncipe", "Antoine de Saint-Exupéry", 95, 2022, "Faro editorial");
        System.out.println("Titulo: " + livroUm.getTitulo());
        System.out.println("Emprestado? " + livroUm.isEmprestimo());
        livroUm.emprestar();
        livroUm.devolver();
        livroUm.vender();

        System.out.println("\n");

        Estudante estudanteUm = new Estudante("Maria", "Informática", 20, "maria10@gmail.com", "2025-100-98-4");
        System.out.println("Matricula ativa? " + estudanteUm.isAtiva());
        estudanteUm.atualizarInformacoes("Maria Clara", "Ciência da Computação", 21, "mariaclara11@gmail.com");
        estudanteUm.matricular();
        estudanteUm.desmatricular();

        System.out.println("\n");

        Produto produtoUm = new Produto("Notebook", 4000.00, 10, "Eletrônicos", "Lenovo");
        System.out.println("Preco: " + produtoUm.getPreco());
        produtoUm.adicionarEstoque(10);
        produtoUm.removerEstoque(5);
        produtoUm.aplicarDesconto(10);

        System.out.println("\n");

        Veiculo veiculoUm = new Veiculo("Toyota", "Corolla", 2022, "Prata", 120000.00);
        System.out.println("Ano: " + veiculoUm.getAno());
        veiculoUm.iniciar(); 
        veiculoUm.parar(); 

        System.out.println("\n");

        Funcionario funcionarioUm = new Funcionario("Jõao Silva", "Assistente", 1518.00, "08/01/2024");
        funcionarioUm.setNome("João Silva Mendes");
        System.out.println("Nome: " + funcionarioUm.getNome());
        funcionarioUm.promover("Analista", 1000); 
        funcionarioUm.demitir(); 
        
        System.out.println("\n");

        Curso cursoUm = new Curso("Sistemas", "12345", 80, "Conteúdos");
        System.out.println("Código: " + cursoUm.getCodigo());
        cursoUm.ativar();
        cursoUm.desativar();

        System.out.println("\n");

        Cliente clienteUm = new Cliente("João Pedro", "123.456.789-01", "joaopedro10@gmail.com", "92345-6789", "Rua Bairro N°1");
        clienteUm.setTelefone("(88) 91234-5678");
        clienteUm.exibirInformacoes();

    }
}