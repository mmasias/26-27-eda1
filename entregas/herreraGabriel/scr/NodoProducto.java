public class NodoProducto {

    private Producto valor;
    private NodoProducto siguiente;

    public NodoProducto(Producto valor) {
        this.valor = valor;
        this.siguiente = null;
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
