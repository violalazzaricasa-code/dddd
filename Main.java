
package Esercizio_3;

import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		
		Scanner tast = new Scanner (System.in);
		AnalisiNumeri AnalisiNumeri = new AnalisiNumeri();

		for(int i=0; i<10; i++) {
			System.out.println("Inserisci numero: ");
			AnalisiNumeri.numeri[i] = tast.nextInt();
			
		}
		
		AnalisiNumeri.contaPari();
		AnalisiNumeri.contaDispari();
		AnalisiNumeri.numeroMaggiore();
		AnalisiNumeri.stampaRisultato();
	}

}
