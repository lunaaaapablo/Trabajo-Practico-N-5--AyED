package recursos;

public class Nodo {
	private Object nodoInfo; // campo del nodo que guarda informacion
	private Nodo nextNodo;   //campo  del nodo que tiene la direccion al siguiente nodo , enlance
	
	public Nodo(Object nodoInfo) {
		this(nodoInfo,null);     //constructor
	} 
	
	public Nodo(Object nodoInfo, Nodo nextNodo) {
		this.nodoInfo = nodoInfo;
		this.nextNodo = nextNodo; //constructor
	}
	
	public void setNodoInfo(Object nodoInfo) {
		this.nodoInfo = nodoInfo;  //cambiar info del nodo
	}
	
	public void setNextNodo(Nodo nextNodo) {
		this.nextNodo = nextNodo;  //cambiar el nodo siguiente
	}
	
	public Object getNodoInfo() {
		return this.nodoInfo;     //obtener info sobre el nodo 
	}
	
	public Nodo getNextNodo() {
		return this.nextNodo;    //obtener info sobre el nodo siguiente
	}
}
