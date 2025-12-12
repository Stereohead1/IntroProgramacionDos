package ejercicios3;

import java.util.Random;
import java.util.Scanner;

public class RockPaperScizors {
    public static void main(String[] args) {
        // Array con las opciones
        char[] opciones = {'r', 'p', 's'}; // p = piedra, a = papel, t = tijera
        Random random = new Random();
        Scanner scan = new Scanner(System.in);

        int ganadas = 0;
        int perdidas = 0;

        System.out.println("Juguemos a Piedra (r), Papel (p) o Tijera (s)");
        System.out.println("Gana o pierde 3 veces para terminar.\n");

        while (ganadas < 3 && perdidas < 3) {
            System.out.print("Tu elección (r/p/s): ");
            char jugador = scan.next().toLowerCase().charAt(0);

            // Comprobamos si la opción del jugador es válida
            if (jugador != 'r' && jugador != 'p' && jugador != 't') {
                System.out.println("Opción inválida. Usa r, p o s.");
                continue;
            }

            // Elección aleatoria de la computadora
            char compu = opciones[random.nextInt(opciones.length)];

            System.out.println("La computadora eligió: " + compu);

            // Determinamos el resultado
            if (jugador == compu) {
                System.out.println("Empate!");
            } else if ((jugador == 'r' && compu == 's') ||
                       (jugador == 'p' && compu == 'r') ||
                       (jugador == 's' && compu == 'p')) {
                ganadas++;
                System.out.println("¡Ganaste esta ronda! Ganadas: " + ganadas);
            } else {
                perdidas++;
                System.out.println("Perdiste esta ronda. Perdidas: " + perdidas);
            }

            System.out.println();
        }

        // Resultado final
        if (ganadas == 3) {
            System.out.println(" ¡Ganaste el juego!");
        } else {
            System.out.println(" Perdiste el juego.");
        }

        scan.close();
    }
}
