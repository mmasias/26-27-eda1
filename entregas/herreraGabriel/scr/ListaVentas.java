public class ListaVentas {

    private NodoVenta primero = null;
    private NodoVenta ultimo = null;
    private int cantidad = 0;

    public void insertarAlFinal(Venta valor) {
        NodoVenta nuevo = new NodoVenta(valor);
        if (this.estaVacia()) {
            this.primero = nuevo;
        } else {
            this.ultimo.setSiguiente(nuevo);
        }
        this.ultimo = nuevo;
        this.cantidad++;
    }

    public NodoVenta getPrimero() {
        return this.primero;
    }

    public boolean estaVacia() {
        return this.cantidad == 0;
    }

    public int cantidad() {
        return this.cantidad;
    }
}
