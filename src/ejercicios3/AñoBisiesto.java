package ejercicios3;

public class AñoBisiesto {
    public static void main(String[] args) {
        // Creamos un array con varios años
        int[] años = {1999, 2000, 2004, 1900, 2024, 2025};

        // Recorremos el array con un bucle for
        for (int año : años) {
            // Llamamos a una función que nos dice si es bisiesto
            if (esBisiesto(año)) {
                System.out.println(año + " es un año bisiesto");
            } else {
                System.out.println(año + " no es un año bisiesto");
            }
        }
    }

    // Función que comprueba si un año es bisiesto o no
    public static boolean esBisiesto(int año) {
        if ((año % 4 == 0 && año % 100 != 0) || (año % 400 == 0)) {
            return true; // Es bisiesto
        } else {
            return false; // No lo es
        }
    }
}
