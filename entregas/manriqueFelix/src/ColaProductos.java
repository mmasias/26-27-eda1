public class ColaProductos {
    private class Nodo {
        Producto dato;
        Nodo siguiente;

        Nodo(Producto dato) {
            this.dato = dato;
            this.siguiente = null;
        }
    }

    private Nodo frente;
    private Nodo fin;
    private int cantidad;

    public ColaProductos() {
        this.frente = null;
        this.fin = null;
        this.cantidad = 0;
    }

    public void encolar(Producto producto) {
        Nodo nuevo = new Nodo(producto);
        if (this.estaVacia()) {
            this.frente = nuevo;
            this.fin = nuevo;
        } else {
            this.fin.siguiente = nuevo;
            this.fin = nuevo;
        }
        this.cantidad++;
    }

    public Producto desencolar() {
        if (this.estaVacia()) {
            return null;
        }
        Producto dato = this.frente.dato;
        this.frente = this.frente.siguiente;
        if (this.frente == null) {
            this.fin = null;
        }
        this.cantidad--;
        return dato;
    }

    public boolean estaVacia() {
        return this.frente == null;
    }

    public int getCantidad() {
        return this.cantidad;
    }
}