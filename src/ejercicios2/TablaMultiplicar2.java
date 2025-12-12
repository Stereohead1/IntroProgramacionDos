package ejercicios2;
import java.util.Scanner;

public class TablaMultiplicar2 {
    public static void main(String[] args) {
    	
        Scanner scan = new Scanner(System.in);
        
        int numero;
        
        do {
            System.out.print("Introduce un número (-7 para salir): ");
            numero = scan.nextInt();
            
            if (numero != -7) {
                for (int i = 1; i <= 10; i++)
                    System.out.println(numero + " x " + i + " = " + (numero * i));
            }
        } while (numero != -7);
        
        scan.close();
        
        System.out.println("Programa finalizado.");
    }
}
