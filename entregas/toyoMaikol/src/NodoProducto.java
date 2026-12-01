public final class NodoProducto {
    private final Producto valor;
    private NodoProducto siguiente;

    public NodoProducto(Producto valor) {
        this.valor = valor;
    }

    public Producto getValor() {
        return valor;
    }

    public NodoProducto getSiguiente() {
        return siguiente;
    }

    public void setSiguiente(NodoProducto siguiente) {
        this.siguiente = siguiente;
    }
}
