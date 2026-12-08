package Aprovados;
public class Main {
                public static void main(String[] args) {

        Aluno[] alunos = new Aluno[4];

        alunos[0] = new Aluno("Lucia", 8.0, 9.0);
        alunos[1] = new Aluno("Antenor", 5.0, 6.0);
        alunos[2] = new Aluno("Francisco", 7.0, 7.5);
        alunos[3] = new Aluno("Jurandir", 9.5, 8.5);

        for (int i = 0; i < alunos.length; i++) {

            System.out.println(
                alunos[i].getNome()
                + " | média: "
                + alunos[i].calcularMedia()
            );

        }
        
                System.out.println("Aprovados:");

                for (int i = 0; i < alunos.length; i++) {

            if (alunos[i].calcularMedia() >= 7.0) {

                System.out.println(alunos[i].getNome());


    }
}
}}

