public class App {
    public class Exercicio06 {

    public static int buscarPorNome(Aluno[] alunos, String nome) {

        for (int i = 0; i < alunos.length; i++) {

            if (alunos[i].getNome().equals(nome)) {
                return i;
            }
        }

        return -1;
    }

    public static void main(String[] args) {

        Aluno[] alunos = {
            new Aluno("Arnaldo", 8.0, 9.0),
            new Aluno("luiz", 5.0, 6.0),
            new Aluno("Nial", 7.0, 7.5),
            new Aluno("Oneal", 9.5, 8.5)
        };

        int posicao = buscarPorNome(alunos, "Severino");

        if (posicao != -1) {
            System.out.printf("%s | média: %.2f%n",
                    alunos[posicao].getNome(),
                    alunos[posicao].calcularMedia());
        }

        posicao = buscarPorNome(alunos, "Markin");

        if (posicao == -1) {
            System.out.println("Markin: aluno não encontrado.");
        }
    }
}
        
    }

