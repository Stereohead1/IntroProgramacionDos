package ejercicios3;

import java.util.Scanner;

public class ArrayInverso {

    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);

        System.out.println("Introduce el tamaño del array: ");
        int tam = scan.nextInt();
        int[] numeros = new int[tam];

        // Leer los números del usuario
        for (int i = 0; i < numeros.length; i++) {
            System.out.println("Introduce el número " + (i + 1) + ":");
            numeros[i] = scan.nextInt();
        }

        // Copiar el array original al auxiliar
        int[] auxiliar = new int[numeros.length];
        for (int i = 0; i < numeros.length; i++) {
            auxiliar[i] = numeros[i];
        }

        // Ordenar el array 
        for (int i = 0; i < auxiliar.length - 1; i++) {
            for (int j = 0; j < auxiliar.length - 1 - i; j++) {
                if (auxiliar[j] > auxiliar[j + 1]) {
                    int temp = auxiliar[j];
                    auxiliar[j] = auxiliar[j + 1];
                    auxiliar[j + 1] = temp;
                }
            }
        }

        // Mostrar el array ordenado
        System.out.println("Array ordenado: ");
        for (int num : auxiliar) {
            System.out.print(num + " ");
        }

        scan.close();
    }
}
