package entregas.aguilarAdriana;

class Pila<T> {

    private Nodo<T> cima = null;
    private int tamano = 0;

    void apilar(T dato) {
        Nodo<T> nuevo = new Nodo<>(dato);
        nuevo.setSiguiente(cima);
        cima = nuevo;
        tamano++;
    }

    T desapilar() {
        assert !estaVacia() : "No se puede desapilar de una pila vacía";
        T dato = cima.getDato();
        cima = cima.getSiguiente();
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
