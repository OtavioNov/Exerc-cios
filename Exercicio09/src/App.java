public class App {
    public static void main(String[] args) {

        ContaBancaria[] contas = {
            new ContaBancaria("Zé da Aldeia", 101, 10011, 500.0),
            new ContaBancaria("Francisca Buarque", 201, 10022, 1200.0),
            new ContaBancaria("Raimundo Neto", 102, 20011, 300.0),
            new ContaBancaria("Matheus Ezperanza", 301, 30011, 150.0)
        };

        for (int i = 0; i < contas.length; i++) {

            if (contas[i].getSaldo() < 500.0) {

                contas[i].depositar(100.0);

            }
        }

        for (int i = 0; i < contas.length; i++) {

            System.out.println(
                contas[i].getTitular()
                + " | "
                + contas[i].getSaldo()
            );
        }
    }
}

