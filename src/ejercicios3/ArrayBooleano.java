package ejercicios3;

public class ArrayBooleano {

    public static void main(String[] args) {
        
        // Crear un array booleano de 5 posiciones
        boolean[] valores = new boolean[5];
        
        // Rellenar el array
        for (int i = 0; i < valores.length; i++) {
            if (i % 2 == 0) {        // Si el índice es par
                valores[i] = true;
            } else {                 // Si el índice es impar
                valores[i] = false;
            }
        }
        
        // Mostrar el contenido del array
        System.out.println("Contenido del array booleano:");
        for (int i = 0; i < valores.length; i++) {
            System.out.println("Posición " + i + ": " + valores[i]);
        }
    }
}
