public class App {
    
            public static void main(String[] args) {

        Funcionario[] funcionarios = {
            new Funcionario("Gabriel", 2900.00),
            new Funcionario("Carlos", 3900.00),
            new Funcionario("Tiago", 7100.00),
            new Funcionario("juraci", 1600.00)
        };

        funcionarios[0].aumentarSalario(40);

        for (int i = 0; i < funcionarios.length; i++) {

            double antes = funcionarios[i].getSalario();

            funcionarios[i].aumentarSalario(10);

            double depois = funcionarios[i].getSalario();

            System.out.printf("%s | R$ %.2f -> R$ %.2f%n",
                    funcionarios[i].getNome(),
                    antes,
                    depois);
        }
    }

    }

