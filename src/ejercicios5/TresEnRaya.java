package ejercicios5;
import java.util.Scanner;

public class TresEnRaya {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char[][] tablero = new char[3][3];
        inicializarTablero(tablero);

        char jugadorActual = 'X';
        boolean juegoTerminado = false;

        while (!juegoTerminado) {
            imprimirTablero(tablero);
            System.out.println("Turno del jugador " + jugadorActual);

            int fila = -1, columna = -1;
            boolean jugadaValida = false;

            // Pedir jugada
            while (!jugadaValida) {
                try {
                    System.out.print("Introduce fila (0, 1 o 2): ");
                    fila = sc.nextInt();
                    System.out.print("Introduce columna (0, 1 o 2): ");
                    columna = sc.nextInt();

                    if (fila < 0 || fila > 2 || columna < 0 || columna > 2) {
                        System.out.println("Posición fuera del tablero. Intenta de nuevo.");
                    } else if (tablero[fila][columna] != ' ') {
                        System.out.println("Casilla ocupada. Elige otra.");
                    } else {
                        tablero[fila][columna] = jugadorActual;
                        jugadaValida = true;
                    }
                } catch (Exception e) {
                    System.out.println("Entrada inválida. Usa solo números 0, 1 o 2.");
                    sc.nextLine(); // limpiar buffer
                }
            }

            // Comprobar si hay ganador o empate
            if (hayGanador(tablero, jugadorActual)) {
                imprimirTablero(tablero);
                System.out.println("¡El jugador " + jugadorActual + " ha ganado!");
                juegoTerminado = true;
            } else if (tableroLleno(tablero)) {
                imprimirTablero(tablero);
                System.out.println("Empate. No quedan más jugadas.");
                juegoTerminado = true;
            } else {
                // Cambiar turno
                jugadorActual = (jugadorActual == 'X') ? 'O' : 'X';
            }
        }

        sc.close();
    }

    // Inicializar tablero con espacios vacíos
    public static void inicializarTablero(char[][] tablero) {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                tablero[i][j] = ' ';
            }
        }
    }

    // Imprimir el tablero
    public static void imprimirTablero(char[][] tablero) {
        System.out.println("-------------");
        for (int i = 0; i < 3; i++) {
            System.out.print("| ");
            for (int j = 0; j < 3; j++) {
                System.out.print(tablero[i][j] + " | ");
            }
            System.out.println();
            System.out.println("-------------");
        }
    }

    // Verificar si hay un ganador
    public static boolean hayGanador(char[][] tablero, char jugador) {
        // Filas y columnas
        for (int i = 0; i < 3; i++) {
            if ((tablero[i][0] == jugador && tablero[i][1] == jugador && tablero[i][2] == jugador) ||
                (tablero[0][i] == jugador && tablero[1][i] == jugador && tablero[2][i] == jugador)) {
                return true;
            }
        }
        // Diagonales
        if ((tablero[0][0] == jugador && tablero[1][1] == jugador && tablero[2][2] == jugador) ||
            (tablero[0][2] == jugador && tablero[1][1] == jugador && tablero[2][0] == jugador)) {
            return true;
        }
        return false;
    }

    // Verificar si el tablero está lleno
    public static boolean tableroLleno(char[][] tablero) {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (tablero[i][j] == ' ') {
                    return false;
                }
            }
        }
        return true;
    }
}
