public class Nodo {
    private Objecto dato;
    private Nodo siguiente;

    public Nodo(Objecto dato) {
        this.dato = dato;
        this.siguiente = null;
    }

    public Objecto obtenerDato() {
        return dato;
    }

    public void establecerDato(Objecto dato) {
        this.dato = dato;
    }

    public Nodo obtenerSiguiente() {
        return siguiente;
    }

    public void establecerSiguiente(Nodo siguiente) {
        this.siguiente = siguiente;
    }
}