public class Cola {

    private Nodo primero;
    private Nodo ultimo;
    private int cantidad;

    public Cola() {
        this.primero = null;
        this.ultimo = null;
        this.cantidad = 0;
    }

    public void encolar(int valor) {
        Nodo nuevo = new Nodo(valor, null);
        if (ultimo == null) {
            primero = nuevo;
        } else {
            ultimo.setSiguiente(nuevo);
        }
        ultimo = nuevo;
        cantidad++;
    }

    public int desencolar() {
        assert !estaVacia() : "No se puede desencolar de una cola vacia";
        int valor = primero.getValor();
        primero = primero.getSiguiente();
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
