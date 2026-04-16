package contenedores;

public class PilaExtension extends PilaListasEnlazadas{
	public Object topePila() {
	    if (estaVacia()) {
	        System.out.println("Error: pila vacía");
	        return null;
	    }
	    return getPila().getNodoInfo();
	}
}
