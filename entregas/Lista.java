package entregas;

public class Lista<T> {
    private Nodo<T> cabeza;
    private Nodo<T> ultimo;
    private int tamano;

    public Lista() {
        cabeza = null;
        ultimo = null;
        tamano = 0;
    }

    public void insertarAlFinal(T valor) {
        Nodo<T> nuevo = new Nodo<>(valor, null);
        if (cabeza == null) {
            cabeza = nuevo;
        } else {
            ultimo.setSiguiente(nuevo);
        }
        ultimo = nuevo;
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