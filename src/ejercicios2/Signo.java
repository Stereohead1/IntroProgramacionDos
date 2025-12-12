package ejercicios2;
import java.util.Scanner;


public class Signo {

	public static void main(String[] args) {
		
        Scanner scan = new Scanner(System.in);

		
		System.out.println("Introduzca el tipo de dato a");
        int numero1 = scan.nextInt();
        
        System.out.println("Introduzca el tipo de dato b");
        int numero2 = scan.nextInt();
        
     
   
        if (numero1 * numero2 >=0 ) {
			
			System.out.println("Salida incorrecta");

		} else {
			
			System.out.println("Salida correcta");
			
		}
		
		scan.close();
		
	}

}
