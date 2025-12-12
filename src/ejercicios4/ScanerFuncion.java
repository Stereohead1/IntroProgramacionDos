package ejercicios4;
import java.util.Scanner;


public class ScanerFuncion {

    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);

        System.out.print("Introduce el primer número: ");
        double num1 = scan.nextDouble();

        System.out.print("Introduce el segundo número: ");
        double num2 = scan.nextDouble();

        System.out.println("El resultado de la suma es: " + Sumar.sumarNumero(num1, num2));
        System.out.println("El resultado de la resta es: " + Restar.restarNumero(num1, num2));
        System.out.println("El resultado de la multiplicación es: " + Multiplicar.multiplicarNumero(num1, num2));
        System.out.println("El resultado de la división es: " + Dividir.dividirNumero(num1, num2));

        scan.close();
    }
}
