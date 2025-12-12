package ejercicios3;

public class ValorMaximoInvertido {

    public static void main(String[] args) {
        
        // Array original
        int[] numeros = {12, 5, 23, 7, 89, 3, 45};
        
        // 1️⃣ Encontrar el valor más alto
        int maximo = numeros[0];
        for (int i = 1; i < numeros.length; i++) {
            if (numeros[i] > maximo) {
                maximo = numeros[i];
            }
        }
        
        // 2️⃣ Crear un nuevo array con los valores invertidos
        int[] invertido = new int[numeros.length];
        for (int i = 0; i < numeros.length; i++) {
            invertido[i] = numeros[numeros.length - 1 - i];
        }
        
        // 3️⃣ Mostrar resultados
        System.out.println("El valor más alto del array es: " + maximo);
        
        System.out.print("Array original: ");
        for (int n : numeros) {
            System.out.print(n + " ");
        }
        
        System.out.println(); // Salto de línea
        
        System.out.print("Array invertido: ");
        for (int n : invertido) {
            System.out.print(n + " ");
        }
    }
}
