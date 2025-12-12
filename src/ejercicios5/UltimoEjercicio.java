package ejercicios5;
import java.util.Scanner;

public class UltimoEjercicio {

	public static void main(String[] args) {
		
		Scanner scan = new Scanner(System.in);
        char[][] tablero = new char[3][3];
        char o = 'o';
        char x = 'x';
        int fila = 0;
        int columna = 0;
        int filaCpu = 0; 
        int columnaCpu = 0;			
        
       

        System.out.println("¿Dónde quieres la ficha? ");
        System.out.println("Introduce la fila");
        fila = scan.nextInt();
        System.out.println("Introduce la columna");
        columna = scan.nextInt();
        tablero [fila][columna] = o;

        imprimirTablero(tablero);
        
          
        	
        	if ((tablero [fila][columna] != 'x' && tablero [fila][columna] != 'o')) {
  		
        	} else {
        		tablero [fila][columna] = o;
        	}
        	
        
        
        	
        
        
        
        
        
        
        
        
        
        
        

	}

        public static void imprimirTablero(char [][] tablero ) {
        	for ( int i = 0; i < tablero.length; i++) {
    			for ( int j = 0; j < tablero.length; j++) {
    			
    				System.out.print(tablero [i][j] + "|");
    					
    			}
    				System.out.println();
        	
        }
		
        	
	}

}



/**
 * Realizar un programa que permita a 2 jugadores jugar al 3 en raya
 * 
 * Necesitaremos :  * Un tablero (matriz de 3*3)
 * Pedir a un usuario que realice su jugada
 * Comporbar que no esté colocando su ficha en una casilla ocupada
 * Pedir al otro usuario que realice su jugada
 * Comprobar si hay linea o el tablero está completo
 * Si hay línea indicar que el jugador ha ganado
 * Si el tablero está completo declarar empate
 * 
 * Requisitos:
 * Proteger las lecturas de usuarios de caracteres invalidos (try-catch)
 * Imprimir el tablero deués de cada jugada
 * 
 * Opcional 1: 
 * Dar la opción de jugar contra la CPU
 * La CPU pondrá su ficha en una posición aleatorio no ocupada. Dificultad CPU Fácil
 * 
 * Opcional 2: 
 * La CPU intentará ganar. Dificultad difícil
 * 
 * Para las partes opcionales crear un menú que permita al usuario seleccionar si juega contra otro jugador o la maquina y en qué dificultad

 * 
 */
