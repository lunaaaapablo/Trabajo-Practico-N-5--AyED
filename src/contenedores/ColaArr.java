package contenedores;

import recursos.OperacionesContenedoresLineales;

public class ColaArr implements OperacionesContenedoresLineales {
	private Object[] cola;
	private int finalC, frenteC;//final es la posicon del ultimo elemento de la cola y frente señaliza la posicion anterior al frente o sea si tengo algo en la posicion 0 frente es tam-1
	private int tamCola;

	public ColaArr(int tamCola) {
		this.tamCola = tamCola + 1;
		this.cola = new Object[this.tamCola];
		limpiar();    //constructor
	}

	public void limpiar() {
		this.finalC = this.frenteC = tamCola - 1; //si mi cola esta vacia hara referencia a la ultima posicion valida
	}

	public void meter(Object elemento) {
		if (!estaLlena()) {   //si no esta llena
			if (this.finalC == this.tamCola - 1){  //pregunta donde esta el final
				this.finalC = 0;
			}else{
				incrementaFinal(); 
			}
			this.cola[this.finalC] = elemento; 
		} else {
				System.out.println("Error. Cola llena...");
			}
	}
	
	
	public boolean estaLlena() {
		int p; //el rol de p es buscar la posicion en donde se va a poner 
		if (this.finalC == this.tamCola - 1){
			p = 0;  //si final esta en la ultima posicion valida entonces se pasa a 0 ya que es como un ciruclo 0,1,2,3,0,1,2,3,0...
		}else{
			p = this.finalC + 1;
		}
		return (p == this.frenteC);  //si p es igual a frente es porque ya esta llena
	} 
		
	public Object sacar() {
		Object elemento = null;  //creo un objeto nulo
		if (!estaVacia()){   //si es que la cola NO esta vacia
			if (this.frenteC == this.tamCola - 1){ //pregunto por la posicion del frente
				this.frenteC = 0;
			}else{
				incrementaFrente(); //como sabemos frente es la poscion anterior al frente original por eso incrementa
			}
			elemento = this.cola[this.frenteC];// y luego frente es el elemento a sacar
		} else {
			System.out.println("Error. Cola vacia...");
		}
		return elemento;
	}	
	
	public boolean estaVacia() {
		return this.finalC ==  this.frenteC ; //si son iguales entonces esta vacia
	}
	
	private void incrementaFinal() {  // son metodos privados propias de la implementacion del cola
		this.finalC++; 
		}
	
	private void incrementaFrente() {
		this.frenteC++; 
		}	

}
