package ejercicios3;

public class OrdenarArray {
    public static void main(String[] args) {

        // 1️⃣ Creamos el array original
        int[] numeros = {5, 2, 9, 1, 7};

        // 2️⃣ Creamos un array auxiliar del mismo tamaño
        int[] ordenado = new int[numeros.length];

        // 3️⃣ Copiamos el contenido del original al auxiliar
        for (int i = 0; i < numeros.length; i++) {
            ordenado[i] = numeros[i];
        }

        // 4️⃣ Ordenamos el array auxiliar (forma sencilla con Arrays.sort)
        java.util.Arrays.sort(ordenado);

        // 5️⃣ Mostramos los resultados
        System.out.println("Array original:");
        for (int n : numeros) {
            System.out.print(n + " ");
        }

        System.out.println("\nArray ordenado:");
        for (int n : ordenado) {
            System.out.print(n + " ");
        }
    }
}
