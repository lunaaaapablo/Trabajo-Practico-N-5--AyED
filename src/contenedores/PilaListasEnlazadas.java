package contenedores;

import recursos.OperacionesContenedoresLineales;
import recursos.Nodo;

public class PilaListasEnlazadas implements OperacionesContenedoresLineales{
    private Nodo pila;//pila es el tope
	
	public PilaListasEnlazadas() { 
		limpiar(); // creo pilo = null ,asi no apunta a ninguna posicion indeseada
	}
	
	protected Nodo getPila() {//protected permite acceso desde subclases
	    return this.pila;
	}
	public void meter(Object elemento) {
		this.pila = new Nodo(elemento, this.pila);
		// la cabeza es el elemento ingresado
	} 

	public boolean estaVacia() {
		return (this.pila == null); //si pila es igual a null es porque esta vacia
	} 
	
	public void limpiar() {
		this.pila = null; //limpiar quiere decir q la pila este vacia
	}
	
	public Object sacar() {
		Object elemento = null; //creo objeto nulo
		if (!estaVacia()){ // sino esta vacia porque no tiene sentido sacar de una lista llena
			elemento = this.pila.getNodoInfo(); //saco el elemento de la cabeza
			this.pila = this.pila.getNextNodo();//ahora la cabeza es el siguiente nodo
		}else{
			System.out.println("Error sacar. Pila vacia");}
		return elemento; 
	}
	
	public void muestra(){
		Nodo temp;  //creo un nodo temporal
		if (!estaVacia()){ //sino esta vacia
			temp = this.pila; //temporal es igual a la cabeza
			while (temp != null){  //recorro la lista mientras que sea distinto de nulo
				System.out.println("Elemento " + temp.getNodoInfo().toString()); 
				temp = temp.getNextNodo(); //avanzo al sig nodo
			}
		}else{
			System.out.println("Error muestra. Pila vacia");
		}
	}
}
