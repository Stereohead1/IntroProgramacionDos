package ejercicios5;

public class Pokemon {

	private static final String PLANTA = "Planta";
	private static final String FUEGO = "Fuego";
	private static final String AGUA = "Agua";

	public static void main(String[] args) {
		
		String bulbasaurTipo = PLANTA;
		int bulbasaurhp= 100;
		int bulbasaurdmg= 20;
		
		String charmanderTipo= FUEGO;
		int charmanderhp= 100;
		int charmanderdmg= 20;
		
		String squirtleTipo= AGUA;
		int squirtlehp =100;
		int squirtledmg= 20;
		
		
		System.out.println("Charmander ataca a Bulbasaur");
        int dano = calcDamage(charmanderTipo, bulbasaurTipo, charmanderdmg);
        bulbasaurhp = puntosSaludRestantes(bulbasaurhp, dano);
        System.out.println("Daño causado: " + dano);
        System.out.println("Salud restante de Bulbasaur: " + bulbasaurhp);
    
		
	}


	public static int calcDamage(String tipo1, String tipo2, int dmg) {
		
		int finalDmg;
       
		if ((tipo1 == FUEGO && tipo2 == PLANTA) || (tipo1 == PLANTA && tipo2 == AGUA) || (tipo1 == AGUA && tipo2 == FUEGO)) {
			finalDmg = dmg*2;
        } else {
        	finalDmg = dmg;
        }

        return finalDmg;
    }
		
	public static int puntosSaludRestantes(int saludpokemonatacado, int dannocausadoporpokemonatacante) {
        
		int saludRestante;
		
		saludRestante = saludpokemonatacado - dannocausadoporpokemonatacante;
		
		return saludRestante;
    }
		
			
		
}


