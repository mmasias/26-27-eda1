public class Cola<E> {
    private Nodo<E> primero;
    private Nodo<E> ultimo;
    private int cantidad;

    public void encolar(E valor) {
        Nodo<E> nuevo = new Nodo<>(valor, null);
        if (ultimo == null) {
            primero = nuevo;
        } else {
            ultimo.siguiente = nuevo;
        }
        ultimo = nuevo;
        cantidad++;
    }

    public E desencolar() {
        assert !estaVacia();
        E valor = primero.valor;
        primero = primero.siguiente;
        cantidad--;
        if (primero == null) {
            ultimo = null;
        }
        return valor;
    }

    public boolean estaVacia() {
        return primero == null;
    }

    public int cantidad() {
        return cantidad;
    }
}
