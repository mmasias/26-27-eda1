package entregas.huidobroMarcos;
public class Lista<T> {

    private Nodo<T> primero;

    public Lista() {
        primero = null;
    }

    public void insertar(T dato) {
        Nodo<T> nuevo = new Nodo<>(dato);

        if (primero == null) {
            primero = nuevo;
        } else {
            Nodo<T> actual = primero;

            while (actual.getSiguiente() != null) {
                actual = actual.getSiguiente();
            }

            actual.setSiguiente(nuevo);
        }
    }

    public boolean estaVacia() {
        return primero == null;
    }

    public Nodo<T> getPrimero() {
        return primero;
    }
}
