package cinemaposti;
import java.util.Scanner;
public class MainCinemaPosti {

	public static void main(String[] args) {
	Scanner scanner = new Scanner(System.in);
	System.out.println ("Inserisci il numero degli spettatori: ");
	int spettatori =scanner.nextInt();
	SalaCinema cinema= new SalaCinema();
	cinema.generaBiglietti(spettatori);
	cinema.stampaRiepilogo();
	

	}

}
