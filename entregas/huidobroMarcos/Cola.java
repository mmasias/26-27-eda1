package entregas.huidobroMarcos;
public class Cola<T> {

    private Nodo<T> primero;
    private Nodo<T> ultimo;

    public Cola() {
        primero = null;
        ultimo = null;
    }

    public void encolar(T dato) {
        Nodo<T> nuevo = new Nodo<>(dato);

        if (ultimo == null) {
            primero = nuevo;
            ultimo = nuevo;
        } else {
            ultimo.setSiguiente(nuevo);
            ultimo = nuevo;
        }
    }

    public T desencolar() {
        if (primero == null) {
            return null;
        }

        T dato = primero.getDato();
        primero = primero.getSiguiente();

        if (primero == null) {
            ultimo = null;
        }

        return dato;
    }

    public boolean estaVacia() {
        return primero == null;
    }

    public T primero() {
        if (primero == null) {
            return null;
        }

        return primero.getDato();
    }
}
