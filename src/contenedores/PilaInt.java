/*Ejercicio 8:
Dada una pila de enteros (use la clase que implementa el TAD Pila, con array estático y con
lista enlazada) y dos valores enteros, reemplazar el primero 
por el segundo entero (si se encuentra en la pila).
Especificar claramente las pre y post-condición de la operación a desarrollar.

1)pido los enteros
2)recorro la lista 
3)recorro la lista y copio en otra auxiliar lo elementos y cuando encuentre el numero lo cambio
4)termino de recorrer
 */



package contenedores;

public class PilaInt extends PilaListasEnlazadas {
	
	public void reemplazar(int aReemplazar, int aInsertar) {
	    if (estaVacia()) {
	        System.out.println("Pila vacía"); 
	        return;
	    }

	    PilaListasEnlazadas aux = new PilaListasEnlazadas(); //creo el auxiliar
	    Object elem; //elemento a insertar

	    // Paso 1: recorrer pila original
	    while (!this.estaVacia()) {//“MIENTRAS la pila NO esté vacía”
	        elem = this.sacar(); //saco el elemento

	        if ((int) elem == aReemplazar) { //si es igual 
	            aux.meter(aInsertar); //meto a insertar
	        } else {
	            aux.meter(elem); 
	        }
	    }

	    // Paso 2: restaurar pila original
	    while (!aux.estaVacia()) {
	        this.meter(aux.sacar());
	    }
	}
	
}
/*
 Pre-condición
La pila puede estar vacía o no
Se reciben dos enteros válidos
 Post-condición
Si el elemento existe → se reemplaza
La pila mantiene el orden original
*/