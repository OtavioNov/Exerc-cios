ublic class Ordenacao {

    public static void ordenar(int[] numeros) {

        for (int i = 0; i < numeros.length - 1; i++) {

            for (int j = 0; j < numeros.length - 1 - i; j++) {

                if (numeros[j] > numeros[j + 1]) {

                    int auxiliar = numeros[j];

                    numeros[j] = numeros[j + 1];

                    numeros[j + 1] = auxiliar;
                }
            }
        }
    }
}