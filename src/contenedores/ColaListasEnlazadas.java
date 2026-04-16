package contenedores;

import recursos.*; //importo todo el contenido del paquete de recursos

public class ColaListasEnlazadas implements OperacionesContenedoresLineales {
	private Nodo frenteC, finalC; //frente es el elemento que llego antes y esta primero en la cola ,
	                              // final es el ultimo que llego a la cola
	
	public ColaListasEnlazadas() { //constructor, apunta a null para que no apunte a una direccion no valida
		limpiar();
	}

	public boolean estaVacia() {
		return (this.frenteC == null); //frente 
	} 

	public void meter(Object elemento) {
		Nodo nuevo = new Nodo(elemento);

		if (estaVacia()) {// si esta vacia es porque frente y final son igual a null
		    this.frenteC = nuevo;
		    this.finalC = nuevo;
		    } else {
		        this.finalC.setNextNodo(nuevo); //lo agrego al sig del final
		        this.finalC = nuevo;//ahora el final es el que se agrego
		    }
	}
	/*
	 * public void meter(Object elemento) {
	 * if(!estaVacia()){
	 *    this.finalC.setNextNodo(new Nodo(elemento));
	 *    this.finalC = this.finalC.getNextNodo();
	 * }else{
	 *    this.frenteC = this.finalC = new Nodo(elemento);
	 * }
	 */
	
	public Object sacar() {
		Object elemento = null;
		if (estaVacia() == false) {  //!estaVacia()
			elemento = this.frenteC.getNodoInfo(); //elemento es igual al frente
			this.frenteC = this.frenteC.getNextNodo(); //ahora el frente es el que estaba despues del frente que se saco
			if (estaVacia()) {
				this.finalC = null; 
			}
		}else{
			System.out.println("Error sacar. Cola vacia");
		}
		return elemento;
	}
	
	public void limpiar() {
		this.frenteC = this.finalC = null;
	}
	
}
/*
 * Cola = FIFO
Insertar → en finalC
Sacar → desde frenteC
Si queda vacía → ambos en null
 */