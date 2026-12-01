public final class Cola {
    private NodoProducto primero;
    private NodoProducto ultimo;
    private int tamano;

    public void encolar(Producto valor) {
        NodoProducto nuevo = new NodoProducto(valor);
        if (ultimo == null) {
            primero = nuevo;
        } else {
            ultimo.setSiguiente(nuevo);
        }
        ultimo = nuevo;
        tamano++;
    }

    public Producto desencolar() {
        if (primero == null) {
            throw new IllegalStateException("No se puede desencolar una cola vacia");
        }
        Producto valor = primero.getValor();
        primero = primero.getSiguiente();
        if (primero == null) {
            ultimo = null;
        }
        tamano--;
        return valor;
    }

    public Producto consultarPrimero() {
        if (primero == null) {
            throw new IllegalStateException("La cola esta vacia");
        }
        return primero.getValor();
    }

    public int tamano() {
        return tamano;
    }

    public boolean estaVacia() {
        return tamano == 0;
    }

}
