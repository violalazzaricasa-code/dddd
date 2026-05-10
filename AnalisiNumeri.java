/*
🔹 Metodi:

int contaPari() → restituisce il numero di valori pari presenti nell’array

int contaDispari() → restituisce il numero di valori dispari presenti nell’array

int numeroMaggiore() → restituisce il numero più grande presente nell’array

void stampaRisultato() → stampa:

Numero di valori pari

Numero di valori dispari

Numero maggiore*/
package Esercizio_3;

public class AnalisiNumeri {
	
	int[] numeri = new int[10];
	int npari=0, ndispari=0, max=0;
	
	int contaPari() {
		for(int i=0; i<10; i++){
			if(numeri[i]%2==0){
		     npari++;
			}
		}
		return npari;
	}

	int contaDispari() {
		for(int i=0; i<10; i++){
			if(numeri[i]%2!=0){
		     ndispari++;
			}
		}
		return ndispari;
	}

	int numeroMaggiore() {
		for(int i=0; i<10; i++){
			if(numeri[i]>max){
		     max=numeri[i];
			}
		}
		return max;
	}

	void stampaRisultato() {
		System.out.println("Numero pari: " + npari);
		System.out.println("Numero dispari: " + ndispari);
		System.out.println("Numero maggiore: " + max);
	
	}


}
