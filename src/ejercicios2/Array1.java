package ejercicios2;
import java.util.Scanner;

public class Array1 {

	public static void main(String[] args) {

		
        Scanner scan = new Scanner(System.in);
        
        System.out.print("Introduce un número: ");
        
        int numero = scan.nextInt(); // se crea la variable de número que se va a pedir al usuario
        		
        char [] array = new char [numero]; // se crea el array y se introduce el numero dentro
        
        char letra = 'b'; // declaro la letra b como el contenido que le añadiré después
        
        for (int i = 0; i < array.length; i++) {   //se recorre el array desde 0 hasta su longitud, sumando 1 hasta llegar al final
       
        	array [i] = letra; //y ahora igualo el array a la letra introducida
        }
        
        for (int i = 0; i < array.length; i++) {
        System.out.println(array [i]); //imprimo el array por pantalla después de haber modificado su contenido
        
        }
        
        
        
        scan.close();
 


	}

}
