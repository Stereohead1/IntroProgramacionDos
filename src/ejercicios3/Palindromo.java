package ejercicios3;

public class Palindromo {

	public static void main(String[] args) {

		char [] caracteres = {'j', 'f', 'c', 'c', 'f', 'k'};
		boolean esPalíndromo = true;
		
		for (int i = 0; i < caracteres.length / 2; i++) {
            if (caracteres[i] != caracteres[caracteres.length - 1 - i]) {
                esPalíndromo = false;
                
            }
        }

        if (esPalíndromo) {
            System.out.println("Es un palíndromo");
        } else {
            System.out.println("No es un palíndromo");
        }          
               
        
	}

}
