package ejercicios5;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Programa {

	public static void main(String[] args) {
		
        Scanner scan = new Scanner(System.in);        
        
        System.out.println("Introduce un número entero: ");
        
System.out.println("Introduce un número entero: ");
        
        try {
        	System.out.println("Introduce un entero");
        	int entero1 = scan.nextInt();
        	System.out.println("Introduce un entero");
        	int entero2 = scan.nextInt();
        	int [][]matriz = new int [entero1][entero2];
        			
        } catch (InputMismatchException e) {
        	scan.next();	
        } finally {
        	scan.close();
        	System.out.println("ya estaría");
        }
		
	}
	
	
	public static int pideValores() {
        Scanner scan = new Scanner(System.in);
        System.out.print("Introduce la longitud de filas: " + "Introduce la longitud de columnas: ");
        int longitudFilas = scan.nextInt();
        int longitudColumnas = scan.nextInt();
        scan.close();
        return longitudFilas + longitudColumnas;
    }
	
	public static int[][] creaArray(int longitudFilas, int longitudColumnas) {
	    int[][] numeros = new int[longitudFilas][longitudColumnas];

	    for (int i = 0; i < longitudFilas; i++) {
	    }
	    for (int j = 0; j < longitudColumnas; j++) {
	    }

	    return numeros;
	}
		
	

}

/**
 * Escribe un programa haciendo uso de funciones que pida al usuario 2 valores por pantalla e inicialice un
 * array bidimensional con esos valores siendo el primero las filas y el segundo las columnas
 * 
 * Llena el array de números aleatorios, imprimir el array por pantalla
 * 
 * proteger la entrada del usuario para que no introduzca valores que no sean enteros
 * 
 * si el valor no es entero volver a pedir que introduzca el valor
 * 
 * 
 * 
 * en lugar de llenar el array de numeros aleatorios alternar entre  X y 0 como si fuera un tablero de ajedrez
 * 
 * {X,0,X
 * 0,X,0
 * X,0,X}
 * 
	
 */