public class Lista<T> {

    private NodoLista<T> primero;
    private NodoLista<T> ultimo;
    private int tamanio;

    public Lista() {
        this.primero = null;
        this.ultimo = null;
        this.tamanio = 0;
    }

    public void insertarAlFinal(T dato) {
        NodoLista<T> nuevo = new NodoLista<>(dato);
        if (ultimo == null) {
            primero = nuevo;
        } else {
            ultimo.setSiguiente(nuevo);
        }
        ultimo = nuevo;
        tamanio++;
    }

    public T obtener(int posicion) {
        assert posicion >= 0 && posicion < tamanio : "Posicion fuera de rango";
        NodoLista<T> actual = primero;
        for (int i = 0; i < posicion; i++) {
            actual = actual.getSiguiente();
        }
        return actual.getDato();
    }

    public boolean estaVacia() {
        return tamanio == 0;
    }

    public int tamanio() {
        return tamanio;
    }
}
