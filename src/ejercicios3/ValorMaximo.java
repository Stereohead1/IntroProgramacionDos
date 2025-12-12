package ejercicios3;

public class ValorMaximo {

    public static void main(String[] args) {
        
        // Array previamente inicializado
        int[] numeros = {12, 5, 23, 7, 89, 3, 45};
        
        // Suponemos que el primer elemento es el máximo al inicio
        int maximo = numeros[0];
        
        // Recorremos el array
        for (int i = 1; i < numeros.length; i++) {
            if (numeros[i] > maximo) {   // Si encontramos un número mayor
                maximo = numeros[i];     // Lo guardamos como nuevo máximo
            }
        }
        
        // Mostramos el resultado
        System.out.println("El valor más alto del array es: " + maximo);
    }
}
