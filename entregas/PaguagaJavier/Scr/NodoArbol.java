public class NodoArbol {
    private Object dato;
    private NodoArbol izquierdo;
    private NodoArbol derecho;

    public NodoArbol(Object dato) {
        this.dato = dato;
        this.izquierdo = null;
        this.derecho = null;
    }

    public Object obtenerDato() {
        return dato;
    }

    public void establecerDato(Object dato) {
        this.dato = dato;
    }

    public NodoArbol obtenerIzquierdo() {
        return izquierdo;
    }

    public void establecerIzquierdo(NodoArbol izquierdo) {
        this.izquierdo = izquierdo;
    }

    public NodoArbol obtenerDerecho() {
        return derecho;
    }

    public void establecerDerecho(NodoArbol derecho) {
        this.derecho = derecho;
    }
}