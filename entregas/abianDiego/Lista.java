public class Lista<T> {

    private NodoLista<T> primero;
    private NodoLista<T> ultimo;
    private int tamanio;

    public Lista() {
        primero = null;
        ultimo = null;
        tamanio = 0;
    }

    public void insertarAlFinal(T elemento) {
        NodoLista<T> nuevo = new NodoLista<>(elemento);
        if (ultimo == null) {
            primero = nuevo;
        } else {
            ultimo.setSiguiente(nuevo);
        }
        ultimo = nuevo;
        tamanio++;
    }

    public T obtener(int posicion) {
        assert posicion >= 0 && posicion < tamanio;
        NodoLista<T> actual = primero;
        for (int i = 0; i < posicion; i++) {
            actual = actual.getSiguiente();
        }
        return actual.getElemento();
    }

    public int tamanio() {
        return tamanio;
    }
}
