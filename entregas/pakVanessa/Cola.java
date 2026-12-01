public class Cola<T> {

    private Nodo<T> primero;
    private Nodo<T> ultimo;
    private int cantidad;

    public Cola() {
        primero = null;
        ultimo = null;
        cantidad = 0;
    }

    public void encolar(T dato) {
        Nodo<T> nuevo = new Nodo<T>(dato);

        if (estaVacia()) {
            primero = nuevo;
            ultimo = nuevo;
        } else {
            ultimo.siguiente = nuevo;
            ultimo = nuevo;
        }

        cantidad++;
    }

    public T desencolar() {
        if (estaVacia()) {
            return null;
        }

        T dato = primero.dato;
        primero = primero.siguiente;
        cantidad--;

        if (primero == null) {
            ultimo = null;
        }

        return dato;
    }

    public boolean estaVacia() {
        return primero == null;
    }

    public int getCantidad() {
        return cantidad;
    }
}