package dic10;

public class GestoreTariffa {
	private Cellulare cell;
	
	public GestoreTariffa(Cellulare cell) {
		this.cell = cell;
	}
	
	public void impostaTariffa(double nuovaTariffa) {
		cell.setTariffa(nuovaTariffa);
		System.out.println("Tariffa impostata: " + nuovaTariffa + " centesimi/minuto");
	}
}
