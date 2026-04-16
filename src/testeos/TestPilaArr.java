package testeos;

import contenedores.PilaArr;
import java.util.Scanner;

public class TestPilaArr {
	public static void main(String[] args) {
		Object objAux;  //variable genérica donde vas a guardar lo que sacás de la pila
		Scanner sc1, sc2;//
		int n, elemento; //cantidad y cada número que ingresa el usuario
		
		System.out.println("Ingrese cantidad");
		sc1 = new Scanner(System.in);
		n = sc1.nextInt();
		
		if (n > 0) {//pregunta por las dudas si n no es un numero -
			PilaArr objPila = new PilaArr(n); //creo la pila con capacidad n
			
			for (int i=0; i<n; i++) {
				System.out.println("Ingrese elemento");
				sc2 = new Scanner(System.in);
				elemento = sc2.nextInt();
				
				objPila.meter(new Integer(elemento));				
			}
			
			while (!objPila.estaVacia()) {
				objAux = objPila.sacar();//guardo el elemento que saque en este auxiliar
				if (objAux!=null){  
					System.out.println("Elemento Pila " + objAux.toString());
				}		
			}
			
			objAux = objPila.sacar();
		}
	}

}
