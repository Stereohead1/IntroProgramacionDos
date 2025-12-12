package ejercicios2;

public class Condiciones {

	public static void main(String[] args) {

		char letra= 'a';
		int edad=0;
		int adivine= 55;
		int velocidad = 0;
		char vocal = 'b';
		int inclinacion = 0;
		
		
		

		
		
		
		if (letra  >= 'a' && letra <= 'z') {
			System.out.println("Es minúscula");
			
			} else {
				
				System.out.println("Es mayúscula");	
				
			}
		
		if (edad >=18 && edad <= 65 ) {
			
			System.out.println("Es mayor de edad");	

		} else {
			
			System.out.println("Es menor de edad");	

		}
		
		if (adivine >=1 && adivine <= 100) {
			
			System.out.println("Adivinaste");	
			
		} else {
			
			System.out.println("No adivinaste");	

		}
		
		if (velocidad>= 100) {
			
			System.out.println("La velocidad es mayor de 100 km/h");	

			
		} else {
			
			System.out.println("La velocidad es menor de 100 km/h");	

			
			
		}
				

		if (vocal == 'a' || vocal =='e' || vocal=='i' || vocal=='o' || vocal == 'u')  {
			
			System.out.println("Es vocal sin acento");	

			
		} else {
			
			System.out.println("Es vocal con acento");	
			
		}
			
		
		if (inclinacion >=90) {
			
			System.out.println("la recta está inclinada");	
			
		}
		
		else {
			
			System.out.println("No está inclinada");
		}
			


				
		
		
 
		
		
		
		
	}

}
