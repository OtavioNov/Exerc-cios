package PrecoLivro;

import java.util.Locale;

import PrecoLivro.precoLivro.Livro;

public class Main {
    public static void main(String[] args) {
        
        Livro[] livros = new Livro[5];

        livros[0] = new Livro("Dom Casmurro", "Machado de Assis", 35.90);
        livros[1] = new Livro("Java: Como Programar", "Deitel", 289.00);
        livros[2] = new Livro("O Cortiço", "Aluísio Azevedo", 29.90);
        livros[3] = new Livro("Memórias Póstumas de Brás Cubas",
                "Machado de Assis", 42.50);
        livros[4] = new Livro("Lógica de Programação",
                "Forbellone", 89.90);

        double total = 0;

        for (int i = 0; i < livros.length; i++) {

            total = total + livros[i].getPreco();

        }

        double media = total / livros.length;

        System.out.printf(Locale.forLanguageTag("pt-BR"),
                "Total: R$ %.2f%n", total);

        System.out.printf(Locale.forLanguageTag("pt-BR"),
                "Preço médio: R$ %.2f%n", media);
    
}
    }

