package dic10;

import java.util.Scanner;

public class CellulareTest {

	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);
		Cellulare cell = new Cellulare();
		GestoreCredito gestCredito = new GestoreCredito(cell);
		GestoreTariffa gestTariffa = new GestoreTariffa(cell);
		GestoreChiamate gestChiamate = new GestoreChiamate(cell);
		
		int scelta;
		
		do {
			System.out.println("Menù");
			System.out.println("1 Ricarica");
			System.out.println("2 Imposta tariffa");
			System.out.println("3 Chiama");
			System.out.println("4 Credito");
			System.out.println("5 Contatore chiamate");
			System.out.println("6 Azzera chiamate");
			System.out.println("7 Spegni");
			System.out.print("Scegli: ");
			scelta = input.nextInt();
			
			switch (scelta) {
			
			case 1:
				System.out.print("Importo (5, 10, 25): ");
				double importo = input.nextDouble();
				gestCredito.ricarica(importo);
				break;
			case 2:
				System.out.print("Tariffa in centesimi/minuto: ");
				double tariffa = input.nextDouble();
				gestTariffa.impostaTariffa(tariffa);
				break;
			case 3:
				if (gestChiamate.puoChiamare()) {
				System.out.print("Numero da chiamare: ");
				String numero = input.next();
				System.out.print("Minuti di durata: ");
				int minuti = input.nextInt();
				gestChiamate.chiama(numero, minuti);
				}
				break;
			case 4: 
				gestCredito.visualizzaCredito();
				break;
			case 5:
				gestChiamate.visualizzaChiamate();
				break;
			case 6:
				gestChiamate.azzeraChiamate();
				break;
			case 7:
				System.out.print("Cellulare spento");
				break;
				
			default:
				System.out.println("Scelta non valida");
				System.exit(0);
			}
			
		} while (scelta != 7);
		
		input.close();
	}

}
