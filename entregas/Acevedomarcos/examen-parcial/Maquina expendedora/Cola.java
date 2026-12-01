public class Cola {
    private Nodo primero;
    private Nodo ultimo;
    private int cantidad;

    public void encolar(int valor) {
        Nodo nuevo = new Nodo(valor);

        if (primero == null) {
            primero = nuevo;
        } else {
            ultimo.siguiente = nuevo;
        }

        ultimo = nuevo;
        cantidad++;
    }

    public int desencolar() {
        if (estaVacia()) {
            throw new IllegalStateException("Cola vacia");
        }

        int valor = primero.valor;
        primero = primero.siguiente;

        if (primero == null) {
            ultimo = null;
        }

        cantidad--;
        return valor;
    }

    public boolean estaVacia() {
        return primero == null;
    }

    public int getCantidad() {
        return cantidad;
    }
}