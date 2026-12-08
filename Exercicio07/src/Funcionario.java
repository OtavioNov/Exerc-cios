public class Funcionario {

    private String nome;
    private double salario;

    public Funcionario(String nome, double salario) {
        this.nome = nome;
        this.salario = salario;
    }

    public String getNome() {
        return nome;
    }

    public double getSalario() {
        return salario;
    }

    public void aumentarSalario(double percentual) {

        if (percentual <= 0 || percentual > 30) {
            System.out.println("Percentual inválido.");
        } else {
            salario = salario + (salario * percentual / 100);
        }
    }
}