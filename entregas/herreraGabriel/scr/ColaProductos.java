public class ColaProductos {

    private NodoProducto primero = null;
    private NodoProducto ultimo = null;
    private int cantidad = 0;

    public void encolar(Producto valor) {
        NodoProducto nuevo = new NodoProducto(valor);
        if (this.estaVacia()) {
            this.primero = nuevo;
        } else {
            this.ultimo.setSiguiente(nuevo);
        }
        this.ultimo = nuevo;
        this.cantidad++;
    }

    public Producto desencolar() {
        if (this.estaVacia()) {
            return null;
        }
        Producto valor = this.primero.getValor();
        this.primero = this.primero.getSiguiente();
        if (this.primero == null) {
            this.ultimo = null;
        }
        this.cantidad--;
        return valor;
    }

    public Producto primero() {
        if (this.estaVacia()) {
            return null;
        }
        return this.primero.getValor();
    }

    public boolean estaVacia() {
        return this.cantidad == 0;
    }

    public int cantidad() {
        return this.cantidad;
    }
}
