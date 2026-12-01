
class Pila {

    private Nodo cima;
    private int tamano;

    void apilar(Object dato) {
        Nodo n = new Nodo(dato);
        n.siguiente = cima;
        cima = n;
        tamano++;
    }

    Object desapilar() {
        if (cima == null) {
            return null;
        }
        Object dato = cima.dato;
        cima = cima.siguiente;
        tamano--;
        return dato;
    }

    int tamano() {
        return tamano;
    }

    boolean estaVacia() {
        return tamano == 0;
    }
}
