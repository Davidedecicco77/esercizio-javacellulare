package dic10;

public class GestoreChiamate {
	private Cellulare cell;
	
	public GestoreChiamate(Cellulare cell) {
		this.cell = cell;
	}
	
	public boolean puoChiamare() {
		if (cell.getCredito() <= 0) {
			System.out.println("SMS: Credito insufficiente, non puoi effettuare la chiamata");
			return false;
		}
		
		if (cell.getTariffa() <= 0) {
			System.out.println("SMS: Tariffa non impostata, imposta prima la tariffa.");
			return false;
		}
		
		return true;
	}
	
	public void chiama(String numero, int minuti) {
		
		double costo = (minuti * cell.getTariffa()) / 100;
		System.out.println("Stai chiamando " + numero + "...");
		
		if (costo > cell.getCredito()) {
			System.out.println("SMS: Credito insufficente, chiamata interrotta");
			cell.setCredito(0);
		}else {
			cell.setCredito(cell.getCredito() - costo);
			System.out.println("Chiamata terminata. Costo: " + costo + " €");
			System.out.println("Credito residuo: " + cell.getCredito() + " €");
		}
		
		cell.setChiamate(cell.getChiamate() + 1);
	}
	
	public void visualizzaChiamate() {
		System.out.println("Chiamate effettuate: " + cell.getChiamate());
	}
	
	public void azzeraChiamate() {
		cell.setChiamate(0);
		System.out.println("SMS: Contatore chiamate azzerato");
	}
}
