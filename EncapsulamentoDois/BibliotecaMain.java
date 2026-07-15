package EncapsulamentoDois;

public class BibliotecaMain {

    public static void main(String[] args) {
        Livro livroUm = new Livro("Titulo", "Autor", 2024, 2);
        Livro livroDois = new Livro("Titulo2", "Autor2", 2025, 3);

        System.out.println(livroUm.getTitulo());
        System.out.println(livroUm.getAutor());
        System.out.println(livroUm.getAnoPublicacao());
        System.out.println("Está disponível? " + livroUm.isDisponivel());
        System.out.println("Exemplares: " + livroUm.getExemplares() + "\n");

        System.out.println(livroDois.getTitulo());
        System.out.println(livroDois.getAutor());
        System.out.println(livroDois.getAnoPublicacao());
        System.out.println("Está disponível? " + livroDois.isDisponivel());
        System.out.println("Exemplares: " + livroDois.getExemplares() + "\n");

        livroUm.setExemplares(-1);
        livroUm.setExemplares(0);
        System.out.println("LivroUm pode emprestar? " + livroUm.podeEmprestar());
        System.out.println("LivroUm está disponível? " + livroUm.isDisponivel());
        System.out.println("Exemplares de Um: " + livroUm.getExemplares() + "\n");

        System.out.println("LivroDois pode emprestar? " + livroDois.podeEmprestar());

    }
}
