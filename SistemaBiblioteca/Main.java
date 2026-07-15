public class Main {
    
    public static void main(String[] args) {

        Endereco enderecoUm = new Endereco(1, "Rua Primeira", "10", "Casa", "11111-000", "Iguatu", "CE");
        Endereco enderecoDois = new Endereco(2, "Rua Segunda", "20", "Apartamento 45", "22222-000", "Fortaleza", "CE");

        Biblioteca bibliotecaUm = new Biblioteca(1, "Biblioteca Pública");
        Biblioteca bibliotecaDois = new Biblioteca(2, "Biblioteca Central");

        bibliotecaUm.setEndereco(enderecoUm);
        bibliotecaDois.setEndereco(enderecoDois);

        System.out.println("Endereços cadastrados:");
        System.out.println(enderecoUm.getCidade() + " - " + enderecoUm.getEstado());
        System.out.println(enderecoDois.getCidade() + " - " + enderecoDois.getEstado());
        System.out.println();

        Autor autorUm = new Autor(1, "Machado de Assis", 1839, "machado@email.com");
        Autor autorDois = new Autor(2, "Clarice Lispector", 1920, "clarice@email.com");
        Autor autorTres = new Autor(3, "Jorge Amado", 1912, "jorge@email.com");

        System.out.println("Autores cadastrados:");
        System.out.println(autorUm.getNome() + ", " + autorUm.getAnoNascimento());
        System.out.println(autorDois.getNome() + ", " + autorDois.getAnoNascimento());
        System.out.println(autorTres.getNome() + ", " + autorTres.getAnoNascimento() + "\n");

        Livro livroUm = new Livro(1, "978-8594318602", "Dom Casmurro", 208);
        Livro livroDois = new Livro(2, "978-8578886929", "Memórias Póstumas de Brás Cúbas", 356);
        Livro livroTres = new Livro(3, "978-6555320350", "A Hora da Estrela", 88);
        Livro livroQuatro = new Livro(4, "978-8535914061", "Capitães da Areia", 280);

        bibliotecaUm.setLivro(livroUm);
        bibliotecaUm.setLivro(livroDois);

        bibliotecaDois.setLivro(livroTres);
        bibliotecaDois.setLivro(livroQuatro);

        LivroAutor livroAutorUm = new LivroAutor(1, livroUm, autorUm);
        LivroAutor livroAutorDois = new LivroAutor(2, livroDois, autorUm);
        LivroAutor livroAutorTres = new LivroAutor(3, livroTres, autorDois);
        LivroAutor livroAutorQuatro = new LivroAutor(4, livroQuatro, autorTres);

        LivroAutor[] associacoes = {livroAutorUm, livroAutorDois, livroAutorTres, livroAutorQuatro};

        Leitor leitorUm = new Leitor(1, "João Silva", 25);
        Leitor leitorDois = new Leitor(2, "Maria Oliveira", 30);

        System.out.println("Leitores cadastrados:");
        System.out.println(leitorUm.getNome() + ", " + leitorUm.getIdade() + " anos");
        System.out.println(leitorDois.getNome() + ", " + leitorDois.getIdade() + " anos\n");

        livroUm.registrarEmprestimo(leitorUm); 
        livroUm.registrarEmprestimo(leitorDois); 
        livroUm.devolverLivro();             
        livroUm.registrarEmprestimo(leitorDois); 

        System.out.println("\nLivros escritos por " + autorUm.getNome() + ":");
        for (LivroAutor livroAutorA : associacoes) {
            if (livroAutorA.getAutor() == (autorUm)) {
                System.out.println("- " + livroAutorA.getLivro().getTitulo());
            }
        }

        System.out.println("\nLivros da " + bibliotecaUm.getNome() + ":");
        for (Livro livrosBiblioteca : bibliotecaUm.getLivro()) {
            System.out.println("- " + livrosBiblioteca.getTitulo());
        }

        System.out.println("\nLivros da " + bibliotecaDois.getNome() + ":");
        for (Livro livrosBiblioteca : bibliotecaDois.getLivro()) {
            System.out.println("- " + livrosBiblioteca.getTitulo());
        }
    }
}