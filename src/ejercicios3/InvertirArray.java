package ejercicios3;

public class InvertirArray {
    public static void main(String[] args) {

        // 1️⃣ Creamos el array original
        int[] numeros = {10, 20, 30, 40, 50};

        // 2️⃣ Creamos un nuevo array del mismo tamaño
        int[] invertido = new int[numeros.length];

        // 3️⃣ Recorremos el array original desde el final hacia el principio
        for (int i = 0; i < numeros.length; i++) {
            // Copiamos el elemento inverso
            invertido[i] = numeros[numeros.length - 1 - i];
        }

        // 4️⃣ Mostramos el resultado
        System.out.println("Array original:");
        for (int n : numeros) {
            System.out.print(n + " ");
        }

        System.out.println("\nArray invertido:");
        for (int n : invertido) {
            System.out.print(n + " ");
        }
    }
}

