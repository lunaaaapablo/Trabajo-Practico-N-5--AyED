package contenedores;

public class PilaIntArr extends PilaArr {
	
	public PilaIntArr(int tamPila) {
		super(tamPila);
		// TODO Auto-generated constructor stub
	}

	public void reemplazar(int aReemplazar, int aInsertar) {
	    if (estaVacia()) {
	        System.out.println("Pila vacía");
	        return;
	    }

	    PilaArr aux = new PilaArr(this.tamPila);
	    Object elem;

	    while (!this.estaVacia()) {
	        elem = this.sacar();

	        if ((int) elem == aReemplazar) {
	            aux.meter(aInsertar);
	        } else {
	            aux.meter(elem);
	        }
	    }

	    while (!aux.estaVacia()) {
	        this.meter(aux.sacar());
	    }
	}
}