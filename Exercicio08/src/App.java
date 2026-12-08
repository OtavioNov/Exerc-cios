public class App {
    public static int contarPorAutor(Livro[] livros, String autor) {

        int contador = 0;

        for (int i = 0; i < livros.length; i++) {

            if (livros[i].getAutor().equals(autor)) {
                contador++;
            }
        }

        return contador;
    }

    public static void main(String[] args) {

        Livro[] livros = {
            new Livro("Dom Casmurro", "Machado de Assis", 35.90),
            new Livro("Java: Como Programar", "Deitel", 289.00),
            new Livro("O Cortiço", "Aluísio Azevedo", 29.90),
            new Livro("Memórias Póstumas de Brás Cubas",
                    "Machado de Assis", 42.50),
            new Livro("Lógica de Programação", "Forbellone", 89.90)
        };

        int quantidade;

        quantidade = contarPorAutor(livros, "Machado de Assis");

        System.out.println("Machado de Assis: "
                + quantidade + " livro(s)");

        quantidade = contarPorAutor(livros, "Clarice Lispector");

        System.out.println("Clarice Lispector: "
                + quantidade + " livro(s)");
    }
}

