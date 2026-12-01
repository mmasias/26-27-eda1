public class ColaProductos {

    private Nodo frente;
    private Nodo fin;
    private int cantidad;

    private static class Nodo {
        Producto producto;
        Nodo siguiente;

        Nodo(Producto producto) {
            this.producto = producto;
            this.siguiente = null;
        }
    }

    public ColaProductos() {
        frente = null;
        fin = null;
        cantidad = 0;
    }

    public void encolar(Producto producto) {
        Nodo nuevo = new Nodo(producto);

        if (estaVacia()) {
            frente = nuevo;
            fin = nuevo;
        } else {
            fin.siguiente = nuevo;
            fin = nuevo;
        }

        cantidad++;
    }

    public Producto desencolar() {
        assert !estaVacia() :
            "No se puede desencolar una cola vacia";

        Producto producto = frente.producto;
        frente = frente.siguiente;
        cantidad--;

        if (frente == null) {
            fin = null;
        }

        return producto;
    }

    public boolean estaVacia() {
        return frente == null;
    }

    public int getCantidad() {
        return cantidad;
    }
}

