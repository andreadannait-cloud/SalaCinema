package cinemaposti;

public class SalaCinema {
	private int [] zonaS = new int [100];
	private int [] zonaD = new int [100];
	private int [] zonaC = new int [100];
	
	private int postiS = 0;
	private int postiD = 0;
	private int postiC = 0;
	
	public void generaBiglietti (int spettatori) {
		int zonaAttuale = 0;
		for (int i = 1; i <= spettatori; i++) {
			if (zonaAttuale == 0) {
				zonaC[postiC] = i;
				postiC++;
			}else if (zonaAttuale == 1) {
				zonaS[postiS] = i;
				postiS++;
			}else {
				zonaD[postiD] = i;
				postiD++;
			}
			zonaAttuale ++;
			if (zonaAttuale == 3 ) {
				zonaAttuale = 0;
			}
		}
	}
	
	public void stampaRiepilogo() {
		System.out.print("Zona centrale: ");
		for (int i = 0; i < postiC; i++) {
			System.out.print(zonaC[i] + " ");
		}
		System.out.println();
		System.out.print("Zona sinistra: ");
		for (int i = 0; i < postiS; i++) {
			System.out.print(zonaS[i] + " ");
		}
		System.out.println();
		System.out.print("Zona destra: ");
		for (int i = 0; i < postiD; i++) {
			System.out.print(zonaD[i] + " ");
		}
		System.out.println();
		System.out.println("Assegnati " + postiS + " posti a sinistra, " + postiC + " posti al centro, " + postiD + " posti a destra; Totale " + (postiS + postiC + postiD) + " spettatori.");
	}
}






