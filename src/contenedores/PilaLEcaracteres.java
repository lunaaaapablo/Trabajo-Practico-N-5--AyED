/*
 * Ejercicio 9: Utilizando la implementación del TAD Pila:
Desarrollar un programa que permita evaluar si una cadena de caracteres está balanceada (o no), respecto al
uso de paréntesis.
Ejemplo:
abc(defg(ijk))(l(mn)op)qr → Respuesta: Si
abc(def))ghij(kl)m → Respuesta: No

 */
package contenedores;

public class PilaLEcaracteres  extends PilaListasEnlazadas{
	public boolean balanceado(String cadena) {
	    PilaListasEnlazadas pila = new PilaListasEnlazadas();//creo una pila aux

	    for (int i = 0; i < cadena.length(); i++) {
	        char c = cadena.charAt(i);

	        if (c == '(') { 
	            pila.meter(c);
	        } else if (c == ')') {
	            if (pila.estaVacia()) {
	                return false; // cierra sin abrir
	            }
	            pila.sacar(); // cancela un '('
	        }
	    }

	    return pila.estaVacia(); // si queda algo sin cerrar → false
	}

}
/*
 * Recorro la cadena
Si encuentro ( → lo meto en la pila
Si encuentro ):
Si la pila está vacía →  error
Si no → saco un (
Al final:
Si la pila está vacía →  balanceado
Si no →  no balanceado
 */