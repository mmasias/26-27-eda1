public class Lista<E> {
    private Nodo<E> primero;
    private Nodo<E> ultimo;
    private int cantidad;

    public void agregar(E valor) {
        Nodo<E> nuevo = new Nodo<>(valor, null);
        if (ultimo == null) {
            primero = nuevo;
        } else {
            ultimo.siguiente = nuevo;
        }
        ultimo = nuevo;
        cantidad++;
    }

    public E obtener(int indice) {
        assert indice >= 0 && indice < cantidad;
        Nodo<E> actual = primero;
        for (int i = 0; i < indice; i++) {
            actual = actual.siguiente;
        }
        return actual.valor;
    }

    public int cantidad() {
        return cantidad;
    }
}
