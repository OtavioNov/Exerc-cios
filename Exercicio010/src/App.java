public class App {
  public static void main(String[] args) {

        int[] numeros = {42, 7, 19, 3, 25};

        System.out.print("Antes: ");

        for (int i = 0; i < numeros.length; i++) {
            System.out.print(numeros[i] + " ");
        }

        Ordenacao.ordenar(numeros);

        System.out.println();

        System.out.print("Depois: ");

        for (int i = 0; i < numeros.length; i++) {
            System.out.print(numeros[i] + " ");
        }
    }
}  
    

