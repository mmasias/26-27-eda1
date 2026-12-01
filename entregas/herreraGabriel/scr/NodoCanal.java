public class NodoCanal {

    private Canal valor;
    private NodoCanal siguiente;

    public NodoCanal(Canal valor) {
        this.valor = valor;
        this.siguiente = null;
    }

    public Canal getValor() {
        return valor;
    }

    public NodoCanal getSiguiente() {
        return siguiente;
    }

    public void setSiguiente(NodoCanal siguiente) {
        this.siguiente = siguiente;
    }
}
