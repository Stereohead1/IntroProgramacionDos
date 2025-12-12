package ejercicios3;

public class ContarNumeros2 {

    public static void main(String[] args) {

        int[] numeros = {1, 4, 1, 2, 8, 1, 2};
        int cuantasVecesAparece = 0;
        int quienApareceMasVeces = 0;
        int yoCuentoLasVeces = 0;

        for (int i = 0; i < numeros.length; i++) {
            yoCuentoLasVeces = 0; // Reiniciamos aquí para cada número

            for (int j = 0; j < numeros.length; j++) {
                if (numeros[i] == numeros[j]) {
                    yoCuentoLasVeces++;
                }
            }

            if (yoCuentoLasVeces > cuantasVecesAparece) {
                cuantasVecesAparece = yoCuentoLasVeces;
                quienApareceMasVeces = numeros[i];
            }
        }

        System.out.println("El que aparece más veces es: " + quienApareceMasVeces +
                           " y aparece " + cuantasVecesAparece + " veces.");
    }
}
