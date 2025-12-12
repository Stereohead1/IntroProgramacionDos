package ejercicios5;
import java.util.Scanner;


public class Funcion1 {
	
	public static void main(String[] args) {
		int longitud = pideLongitud();     
        int[] numeros = creaArray(longitud); 
        muestraNumeros(numeros);     
    }
	
	public static int pideLongitud() {
        Scanner scan = new Scanner(System.in);
        System.out.print("Introduce la longitud del array: ");
        int longitud = scan.nextInt();
        scan.close();
        return longitud;
    }
	
	public static int[] creaArray(int longitud) {
	    int[] numeros = new int[longitud];

	    for (int i = 0; i < longitud; i++) {
	    }

	    return numeros;
	}

	public static void muestraNumeros(int[] numeros) {
        System.out.println("\nLos números introducidos son:");
        for (int i = 0; i < numeros.length; i++) {
            System.out.println("Posición " + i + ": " + numeros[i]);
        }
    }
}

