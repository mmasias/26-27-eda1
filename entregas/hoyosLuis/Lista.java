public class Lista<T> {
    private Nodo<T> primero;
    private int tamaño;

    public Lista() {
        primero = null;
        tamaño = 0;
    }

    public void insertarAlFinal(T valor) {
        Nodo<T> nuevo = new Nodo<>(valor, null);
        if (primero == null) {
            primero = nuevo;
        } else {
            Nodo<T> actual = primero;
            while (actual.getSiguiente() != null) {
                actual = actual.getSiguiente();
            }
            actual.setSiguiente(nuevo);
        }
        tamaño++;
    }

    public T obtener(int posicion) {
        assert posicion >= 0 && posicion < tamaño;
        Nodo<T> actual = primero;
        for (int i = 0; i < posicion; i++) {
            actual = actual.getSiguiente();
        }
        return actual.getValor();
    }

    public int tamaño() {
        return tamaño;
    }
}
