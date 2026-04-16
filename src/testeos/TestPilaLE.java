package testeos;

import contenedores.PilaListasEnlazadas;
import contenedores.PilaExtension;
//import recursos.Nodo;
import java.util.Scanner;

public class TestPilaLE {
	public static void main(String[] args) {
	Object objAux;
	Scanner sc1, sc2;
	int n, elemento; 
	
	System.out.println("Ingrese cantidad");
	sc1 = new Scanner(System.in);
	n = sc1.nextInt();
	
	/*if (n > 0) {
		PilaListasEnlazadas objPila = new PilaListasEnlazadas();
		
		for (int i=0; i<n; i++) {
			System.out.println("Ingrese elemento");
			sc2 = new Scanner(System.in);
			elemento=sc2.nextInt();
			
			objPila.meter(new Integer(elemento));				
		}
		
		while (!objPila.estaVacia()) {
			objAux = objPila.sacar();
			if (objAux != null){
				System.out.println("Elemento Pila " + objAux.toString());
			}		
		}
		
		objAux=objPila.sacar();
	}
	*/
	        PilaExtension pila = new PilaExtension(); 

	        pila.meter(10);
	        pila.meter(20);
	        pila.meter(30);

	        Object tope = pila.topePila();

	        System.out.println("Tope: " + tope); // 30
	}
	}
	

