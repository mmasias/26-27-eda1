public class Lista<T> {
    private static class Nodo<T> { T dato; Nodo<T> siguiente; Nodo(T dato) { this.dato = dato; } }
    private Nodo<T> primero, ultimo;
    private int cantidad;
    public void agregar(T dato) {
        Nodo<T> n = new Nodo<>(dato);
        if (ultimo == null) primero = n; else ultimo.siguiente = n;
        ultimo = n; cantidad++;
    }
    public int tamano() { return cantidad; }
    public T obtener(int i) {
        if (i < 0 || i >= cantidad) throw new IndexOutOfBoundsException();
        Nodo<T> n = primero;
        while (i-- > 0) n = n.siguiente;
        return n.dato;
    }
    public T retirarPrimero() {
        if (cantidad == 0) throw new IllegalStateException("Lista vacía");
        T dato = primero.dato; primero = primero.siguiente; cantidad--;
        if (cantidad == 0) ultimo = null;
        return dato;
    }
}