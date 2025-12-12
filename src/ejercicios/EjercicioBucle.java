package ejercicios;

public class EjercicioBucle {

	public static void main(String[] args) {

		int sumaFor = 0;
        boolean salida = false;
		
		
		for (int i = 0; i<=100 && !salida; i++) {
			sumaFor+=i;

			if (sumaFor>100) {
				salida = true;
				System.out.println("El valor acumulado es: " + i);
				System.out.println("El valor de la suma es: " + sumaFor);
					
			}
		
		}

	}
	
}