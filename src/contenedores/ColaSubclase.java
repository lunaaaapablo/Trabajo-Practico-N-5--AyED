/*
 * Ejercicio 10: 
Escriba métodos (en subclase) para:
a) Obtener el cardinal de una cola.
b) Invertir una cola.
c) Concatenar dos colas, es decir, que coloque los elementos de una al final de la otra.
Nota: especificar las operaciones.

 */

package contenedores;
import recursos.Nodo;

public class ColaSubclase extends ColaListasEnlazadas {
	public int cardinal() {
		ColaListasEnlazadas aux = new ColaListasEnlazadas();
		Object elem;
		
		int contador = 0;
		while(!this.estaVacia()){//recorro la cola
			elem = this.sacar();
			contador ++;
			aux.meter(elem);
		}
		
		while(!aux.estaVacia()) {
			this.meter(aux.sacar());
		}
		return contador;
	}
	//para invertir voy a sacar el final de la original y lo  coloco en mi aux
	public ColaListasEnlazadas invertir() {
	    ColaListasEnlazadas aux = new ColaListasEnlazadas();
	    PilaListasEnlazadas pila = new PilaListasEnlazadas();

	    // Paso 1: pasar cola → pila
	    while (!this.estaVacia()) {
	        pila.meter(this.sacar());
	    }

	    // Paso 2: pasar pila → cola
	    while (!pila.estaVacia()) {
	        aux.meter(pila.sacar());
	    }

	    return aux;
	}
	
	public ColaListasEnlazadas concatenar(ColaListasEnlazadas otra) {
	    ColaListasEnlazadas aux = new ColaListasEnlazadas();
	    ColaListasEnlazadas temp = new ColaListasEnlazadas();
	    Object elem;

	    // Copiar this
	    while (!this.estaVacia()) {
	        elem = this.sacar();
	        aux.meter(elem);
	        temp.meter(elem);
	    }

	    while (!temp.estaVacia()) {
	        this.meter(temp.sacar());
	    }

	    // Copiar otra
	    while (!otra.estaVacia()) {
	        elem = otra.sacar();
	        aux.meter(elem);
	        temp.meter(elem);
	    }

	    while (!temp.estaVacia()) {
	        otra.meter(temp.sacar());
	    }

	    return aux;
	}
	
	/*
	 * Ejercicio 11: Escribir un método que para una pila de enteros,
	 *  genere una cola con los elementos capicúa de
	la pila y mantenga en la pila los elementos no capicúa en el mismo orden.
	 */
	
	private boolean esCapicua(int x) {
	    int original = x;
	    int invertido = 0;

	    while (x != 0) {
	        int d = x % 10;
	        invertido = invertido * 10 + d;
	        x = x / 10;
	    }

	    return original == invertido;
	}
	
	public ColaListasEnlazadas capicua(PilaListasEnlazadas A) {
	    Object elem;
	    ColaListasEnlazadas cola = new ColaListasEnlazadas();
	    PilaListasEnlazadas temp = new PilaListasEnlazadas();
	    PilaListasEnlazadas aux = new PilaListasEnlazadas();

	    // Paso 1: separar
	    while (!A.estaVacia()) {
	        elem = A.sacar();

	        if (esCapicua((int) elem)) {
	            cola.meter(elem);
	        } else {
	            temp.meter(elem);
	        }
	    }

	    // Paso 2: restaurar pila original (orden correcto)
	    while (!temp.estaVacia()) {
	        aux.meter(temp.sacar());
	    }

	    while (!aux.estaVacia()) {
	        A.meter(aux.sacar());
	    }
        // Cada vez que pasás de pila → pila:
        //1 vez → invierte 
        //2 veces → vuelve al original 
	    return cola;
	}
}
