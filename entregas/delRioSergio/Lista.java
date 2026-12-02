public class Lista<T> {
    private Nodo<T> cabeza;
    private int tamano;

    public Lista() {
        cabeza = null;
        tamano = 0;
    }

    public void insertar(T valor) {
        Nodo<T> dummy = new Nodo<>(null, cabeza);
        Nodo<T> actual = dummy;
        while (actual.getSiguiente() != null) {
            actual = actual.getSiguiente();
        }
        actual.setSiguiente(new Nodo<>(valor, null));
        cabeza = dummy.getSiguiente();
        tamano++;
    }

    public T obtener(int posicion) {
        assert posicion >= 0 && posicion < tamano;
        Nodo<T> actual = cabeza;
        for (int i = 0; i < posicion; i++) {
            actual = actual.getSiguiente();
        }
        return actual.getValor();
    }

    public int tamano() {
        return tamano;
    }

    public boolean estaVacia() {
        return cabeza == null;
    }
}
