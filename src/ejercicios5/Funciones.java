package ejercicios5;

import java.util.Random;
import java.util.Scanner;

public class Funciones {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        Random random = new Random();
        final int COSTE_TIRADA = 5;
        char[] simbolos = {'$', '7', 'X'};

        System.out.print("Introduce créditos iniciales: ");
        int dinero = scan.nextInt();

        while (dinero >= COSTE_TIRADA) {
            dinero = restarCredito(dinero, COSTE_TIRADA);

            char r1 = simbolos[random.nextInt(simbolos.length)];
            char r2 = simbolos[random.nextInt(simbolos.length)];
            char r3 = simbolos[random.nextInt(simbolos.length)];

            System.out.println("Resultado: [" + r1 + " " + r2 + " " + r3 + "]");

            if (r1 == '$' && r2 == '$' && r3 == '$') {
                dinero = sumarCredito(dinero, 100);
                System.out.println("🎉 Enhorabuena, has ganado 100 créditos!");
            } else if (r1 == '7' && r2 == '7' && r3 == '7') {
                dinero *= 2;
                System.out.println("🎰 Enhorabuena, tus créditos se han duplicado!");
            } else {
                System.out.println("😢 No hay premio esta vez.");
            }

            System.out.println("Créditos restantes: " + dinero);
            System.out.print("¿Quieres seguir jugando? (s/n): ");
            char seguir = scan.next().toLowerCase().charAt(0);
            if (seguir != 's') {
                break;
            }
        }

        System.out.println("Juego terminado. Créditos finales: " + dinero);
        scan.close();
    }

    public static int sumarCredito(int dinero, int cantidad) {
        return dinero + cantidad;
    }

    public static int restarCredito(int dinero, int cantidad) {
        return dinero - cantidad;
    }
}
