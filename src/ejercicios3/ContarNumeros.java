package ejercicios3;

public class ContarNumeros {

	public static void main(String[] args) {
		
		
		int[] numeros =  {1, 4, 1, 2, 8, 1, 2};

        int contador1=0;
        int contador2=0;
	
        for (int i = 0; i < numeros.length; i++) {
         if (numeros[i] == 1) {
        	 contador1++;
        	 
        } else {
        	
        	contador2++;
        }
         
        }
        	
         if (contador1>contador2) {
        	 System.out.println("El numero 1 es el más repetido");
         
         }else {
        	
       	 System.out.println("El numero 2 es el más repetido");

             
        } 		
		
	}

}
