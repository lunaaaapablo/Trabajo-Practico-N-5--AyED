package testeos;

import recursos.*;
import java.util.Scanner;
import contenedores.ColaListasEnlazadas;

public class TestColaLE {
	public static void main(String [] args) {
		Object objAux;
		Scanner sc1, sc2;
		int n, elemento; 
		
		System.out.println("Ingrese cantidad");
		sc1 = new Scanner(System.in);
		n = sc1.nextInt();
		
		if (n > 0) {
			ColaListasEnlazadas objCola = new ColaListasEnlazadas();
			
			for (int i=0; i<n; i++){
				System.out.println("Ingrese elemento");
				sc2 = new Scanner(System.in);
				elemento = sc2.nextInt();
				
				objCola.meter(new Integer(elemento));				
			}
			
			while (!objCola.estaVacia()) {
				objAux = objCola.sacar();
				if (objAux != null){
					System.out.println("Elemento Cola " + objAux.toString());
				}		
			}
			
			objAux = objCola.sacar();
	}
	}
}
