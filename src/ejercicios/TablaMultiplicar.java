package ejercicios;
import java.util.Scanner;


public class TablaMultiplicar {

	public static void main(String[] args) {
		
		int num;
		
		Scanner scan = new Scanner(System.in);
	    System.out.println(" Introduce un número para hacer su tabla de multiplicar: ");
	    num = scan.nextInt();
	    scan.close();

			System.out.println("Tabla de multiplicar del número " + num);
			for (int i = 0; i<=10; i++) {
				System.out.println(num + "x" + i + "=" + num*1);
				
			
		}
			
			
		
	}

}
