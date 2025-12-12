package ejercicios2;
import java.util.Scanner;


public class TarifaAerea {

	public static void main(String[] args) {
		
		
        Scanner leerEntrada = new Scanner(System.in);
        double kilometros = leerEntrada.nextDouble();
        
        
        final double TARIFA_BASE = 150;
        final double PRECIO_POR_KM = 0.10;
        final double DESCUENTO_LIMITE = 300;
        

  

        if (kilometros < DESCUENTO_LIMITE) {
        	
        	System.out.println(TARIFA_BASE);
        	
 
        } else  {
        	
            double precioFinal = TARIFA_BASE + (PRECIO_POR_KM * (kilometros -DESCUENTO_LIMITE));
            System.out.println(precioFinal);
        	

        	
        }
       
		
		
		leerEntrada.close();
		
		
		
	}

}
