package ejercicios5;

import java.util.InputMismatchException;
import java.util.Scanner;

public class TryCatch {

	public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);
        
        System.out.println("Introduce un número entero: ");
        
        try {
        	int entero = scan.nextInt();
        	System.out.println("Es un entero");
        } catch (InputMismatchException e) {
        	scan.next();	
        } finally {
        	scan.close();
        	System.out.println("ya estaría");
        }
		
	}

}


