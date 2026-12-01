
class Lista {

    private Nodo primero, ultimo;
    private int tamano;

    void anadir(Object dato) {
        Nodo n = new Nodo(dato);
        if (ultimo == null) {
            primero = n;
        } else {
            ultimo.siguiente = n;
        }
        ultimo = n;
        tamano++;
    }

    Object obtener(int posicion) {
        Nodo actual = primero;
        for (int i = 0; i < posicion && actual != null; i++) {
            actual = actual.siguiente;
        }
        return actual == null ? null : actual.dato;
    }

    void vaciar() {
        primero = null;
        ultimo = null;
        tamano = 0;
    }

    int tamano() {
        return tamano;
    }

    boolean estaVacia() {
        return tamano == 0;
    }
}
