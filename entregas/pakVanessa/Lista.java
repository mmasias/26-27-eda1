public class Lista<T> {

    private Nodo<T> primero;
    private Nodo<T> ultimo;
    private int cantidad;

    public Lista() {
        primero = null;
        ultimo = null;
        cantidad = 0;
    }

    public void agregar(T dato) {
        Nodo<T> nuevo = new Nodo<T>(dato);

        if (primero == null) {
            primero = nuevo;
            ultimo = nuevo;
        } else {
            ultimo.siguiente = nuevo;
            ultimo = nuevo;
        }

        cantidad++;
    }

    public T obtener(int posicion) {
        if (posicion < 0 || posicion >= cantidad) {
            return null;
        }

        Nodo<T> actual = primero;

        for (int i = 0; i < posicion; i++) {
            actual = actual.siguiente;
        }

        return actual.dato;
    }

    public void vaciar() {
        primero = null;
        ultimo = null;
        cantidad = 0;
    }

    public int getCantidad() {
        return cantidad;
    }

    public boolean estaVacia() {
        return primero == null;
    }
}