/*
 * Desarrollar el TAD Pila utilizando un array estático (implementando las operaciones de la
interfaz Contenedor). Incluya la operación estaLlena().
 */
package contenedores;

import recursos.OperacionesContenedoresLineales;

public class PilaArr implements OperacionesContenedoresLineales {
	private Object[] pila;
	private int cabeza;
	protected int tamPila;
	
	public PilaArr(int tamPila) {
		this.tamPila = tamPila;
		this.pila = new Object[this.tamPila];
		limpiar(); 
	}

	public void meter(Object elemento) {
		if(!estaLlena()) { //pregunto si la lista no esta llena
			incrementaCabeza();
			this.pila[this.cabeza] = elemento;
		}else {
			System.out.println("Error. Pila llena...");
		}
		
	}

	@Override
	public Object sacar() {
		Object elemento = null;  
		if (!estaVacia()){    //yo no puedo sacar de algo que este vacio
			elemento = this.pila[this.cabeza];  //guardo en elemento a la posicion de cabeza , el ultimo que ingreso
			decrementaCabeza(); //decremento la cabeza ya que saque uno
		} else {
			System.out.println("Error. Pila vacia..");
		}
		return elemento; 
	}
	
	public void limpiar() {
		this.cabeza = -1; // vacio la lista, cuando vacia la lista la cabeza vale -1
	}
	
	public boolean estaLlena() {
		return (this.cabeza == this.tamPila - 1); //devuelve un booleano de acuerdo si esta llena o no
	}
	
	public boolean estaVacia() {
		return (this.cabeza == -1);
	}
	
	private void incrementaCabeza() {
		this.cabeza++; 
	}
		
	private void decrementaCabeza(){
		this.cabeza--;
	}	
	
}



