public class NodoVenta {

    private Venta valor;
    private NodoVenta siguiente;

    public NodoVenta(Venta valor) {
        this.valor = valor;
        this.siguiente = null;
    }

    public Venta getValor() {
        return valor;
    }

    public NodoVenta getSiguiente() {
        return siguiente;
    }

    public void setSiguiente(NodoVenta siguiente) {
        this.siguiente = siguiente;
    }
}
