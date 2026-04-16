/*
Desarrollar el TAD Cola utilizando un array estático (implementando las operaciones de la
interfaz Contenedor). Incluya la operación estaLlena().

 */
package testeos;

import contenedores.ColaArr;
//import java.util.Scanner;

public class TestColaArr {
	public static void main(String[] args) {
		Object objAux; //cola aux para obtener los elementos que saque
		//Scanner sc1, sc2; 
		int n, elemento; 
		ColaArr objCola = new ColaArr(5); 
		
		Integer objInt1, objInt2, objInt3, objInt4, objInt5;
		
		objInt1 = new Integer(10); 
		objInt2 = new Integer(20);
		objInt3 = new Integer(30);
		objInt4 = new Integer(40);
		objInt5 = new Integer(50);
						
		objCola.meter(objInt1);
		objCola.meter(objInt2);
		objCola.meter(objInt3);
		objCola.meter(objInt4);
		objCola.meter(objInt5);
		objCola.meter(objInt1);

		
		while (!objCola.estaVacia()) {
			objAux = objCola.sacar();		
			if (objAux != null) {
				System.out.println("Elemento Cola " + objAux.toString());
			}	
		}		
	}
}
