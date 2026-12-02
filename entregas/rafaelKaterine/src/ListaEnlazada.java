public class ListaEnlazada<T> {
    private Nodo<T> cabeza;

    public ListaEnlazada() {
        cabeza = null;
    }

    public void insertarAlPrincipio(T dato) {
        Nodo<T> nuevo = new Nodo<>(dato);
        nuevo.siguiente = cabeza;
        cabeza = nuevo;
    }

    public void insertarAlFinal(T dato) {
        Nodo<T> nuevo = new Nodo<>(dato);

        if (cabeza == null) {
            cabeza = nuevo;
            return;
        }

        Nodo<T> actual = cabeza;

        while (actual.siguiente != null) {
            actual = actual.siguiente;
        }

        actual.siguiente = nuevo;
    }

    public T obtener(int posicion) {
        Nodo<T> actual = cabeza;

        for (int i = 0; i < posicion; i++) {
            if (actual == null) {
                return null;
            }

            actual = actual.siguiente;
        }

        return actual == null ? null : actual.dato;
    }

    public int tamano() {
        int total = 0;
        Nodo<T> actual = cabeza;

        while (actual != null) {
            total++;
            actual = actual.siguiente;
        }

        return total;
    }

    public boolean estaVacia() {
        return cabeza == null;
    }
}