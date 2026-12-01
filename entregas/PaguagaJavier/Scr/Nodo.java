public class Nodo {
    private Object dato;
    private Nodo siguiente;

    public Nodo(Object dato) {
        this.dato = dato;
        this.siguiente = null;
    }

    public Object obtenerDato() {
        return dato;
    }

    public void establecerDato(Object dato) {
        this.dato = dato;
    }

    public Nodo obtenerSiguiente() {
        return siguiente;
    }

    public void establecerSiguiente(Nodo siguiente) {
        this.siguiente = siguiente;
    }
}