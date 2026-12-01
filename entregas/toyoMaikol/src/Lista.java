public final class Lista {
    private NodoCanal primero;
    private NodoCanal ultimo;
    private int tamano;

    public void agregar(Canal valor) {
        NodoCanal nuevo = new NodoCanal(valor);
        if (ultimo == null) {
            primero = nuevo;
        } else {
            ultimo.setSiguiente(nuevo);
        }
        ultimo = nuevo;
        tamano++;
    }

    public Canal obtener(int indice) {
        if (indice < 0 || indice >= tamano) {
            throw new IndexOutOfBoundsException("Indice fuera de la lista: " + indice);
        }

        NodoCanal actual = primero;
        for (int i = 0; i < indice; i++) {
            actual = actual.getSiguiente();
        }
        return actual.getValor();
    }

    public int tamano() {
        return tamano;
    }

    public boolean estaVacia() {
        return tamano == 0;
    }

}
