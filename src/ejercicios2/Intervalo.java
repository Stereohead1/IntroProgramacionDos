package ejercicios2;
import java.util.Scanner;


public class Intervalo {

	public static void main(String[] args) {
		
        Scanner leerEntrada = new Scanner(System.in);

        
        
		System.out.println("Introduce la llave de la izquierda:");
        char cotaIzquierda = leerEntrada.next().charAt(0);

		System.out.println("Introduce el número de la izquierda:");
        double numIzquierda = leerEntrada.nextDouble();

		System.out.println("Introduce la coma:");
        char coma = leerEntrada.next().charAt(0);

		System.out.println("Introduce el número de la derecha:");
        double numDerecha = leerEntrada.nextDouble();

		System.out.println("Introduce la llave de la derecha:");
        char cotaDerecha = leerEntrada.next().charAt(0);

        
        System.out.println("Es: " + cotaIzquierda + numIzquierda + coma + numDerecha + cotaDerecha);
        
        
        leerEntrada.close();		
		
		
		
		
		
		
	}

}
