package entregas.aguilarAdriana;

class Cola<T> {

    private Nodo<T> primero = null;
    private Nodo<T> ultimo = null;
    private int tamano = 0;

    void encolar(T dato) {
        Nodo<T> nuevo = new Nodo<>(dato);
        if (estaVacia()) {
            primero = nuevo;
        } else {
            ultimo.setSiguiente(nuevo);
        }
        ultimo = nuevo;
        tamano++;
    }

    T desencolar() {
        assert !estaVacia() : "No se puede desencolar de una cola vacía";
        T dato = primero.getDato();
        primero = primero.getSiguiente();
        if (primero == null) {
            ultimo = null;
        }
        tamano--;
        return dato;
    }

    boolean estaVacia() {
        return tamano == 0;
    }

    int tamano() {
        return tamano;
    }
}
