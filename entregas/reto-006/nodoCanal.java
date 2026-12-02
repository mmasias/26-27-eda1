public class nodoCanal {
    private canal dato;
    private nodoCanal siguiente;

    public nodoCanal(canal dato, nodoCanal siguiente) {
        this.dato = dato;
        this.siguiente = siguiente;
    }

    public canal getDato() {
        return dato;
    }

    public nodoCanal getSiguiente() {
        return siguiente;
    }

    public void setSiguiente(nodoCanal siguiente) {
        this.siguiente = siguiente;
    }
}