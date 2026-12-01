public class NodoArbol {
    private Objecto dato;
    private NodoArbol izquierdo;
    private NodoArbol derecho;

    public NodoArbol(Objecto dato) {
        this.dato = dato;
        this.izquierdo = null;
        this.derecho = null;
    }

    public Objecto obtenerDato() {
        return dato;
    }

    public void establecerDato(Objecto dato) {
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