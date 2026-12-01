package entregas.aguilarAdriana;

class Lista<T> {

    private Nodo<T> primero = null;
    private Nodo<T> ultimo = null;
    private int tamano = 0;

    void insertarAlFinal(T dato) {
        Nodo<T> nuevo = new Nodo<>(dato);
        if (estaVacia()) {
            primero = nuevo;
        } else {
            ultimo.setSiguiente(nuevo);
        }
        ultimo = nuevo;
        tamano++;
    }

    T obtener(int posicion) {
        assert posicion >= 0 && posicion < tamano : "Posición fuera de la lista: " + posicion;
        Nodo<T> actual = primero;
        int pasos = 0;
        while (pasos < posicion) {
            actual = actual.getSiguiente();
            pasos++;
        }
        return actual.getDato();
    }

    boolean estaVacia() {
        return tamano == 0;
    }

    int tamano() {
        return tamano;
    }
}
