package dic10;

public class Cellulare {
	private double  creditoDisponibile = 2;
	private int chiamateEffettuate;
	private double tariffa;
	
	public double getCredito() {
		return creditoDisponibile;
	}
	
	public void setCredito(double credito) {
		this.creditoDisponibile = credito;
	}
	
	public int getChiamate() {
		return chiamateEffettuate;
	}
	
	public void setChiamate(int chiamate) {
		this.chiamateEffettuate = chiamate;
	}
	
	public double getTariffa() {
		return tariffa;
	}
	
	public void setTariffa(double tariffa) {
		this.tariffa = tariffa;
	}
}
