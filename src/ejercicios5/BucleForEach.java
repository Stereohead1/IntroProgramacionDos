package ejercicios5;

public class BucleForEach {

	public static void main(String[] args) {

		int [] arrayInt = {1,2,3,4};
		
		for (int valor : arrayInt) {
			if (valor%2==0) {
				System.out.println("valor: " + valor);
				
			}
			
		}
		
		
	}

}
