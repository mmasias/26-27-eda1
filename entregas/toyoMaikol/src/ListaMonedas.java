public final class ListaMonedas {
    private NodoMoneda primero;
    private NodoMoneda ultimo;
    private int tamano;

    public void agregar(int valorCentimos) {
        NodoMoneda nuevo = new NodoMoneda(valorCentimos);
        if (ultimo == null) {
            primero = nuevo;
        } else {
            ultimo.setSiguiente(nuevo);
        }
        ultimo = nuevo;
        tamano++;
    }

    public int obtener(int indice) {
        if (indice < 0 || indice >= tamano) {
            throw new IndexOutOfBoundsException("Indice fuera de la lista: " + indice);
        }

        NodoMoneda actual = primero;
        for (int i = 0; i < indice; i++) {
            actual = actual.getSiguiente();
        }
        return actual.getValorCentimos();
    }

    public int tamano() {
        return tamano;
    }
}
