public final class ListaTubos {
    private NodoTuboMonedas primero;
    private NodoTuboMonedas ultimo;
    private int tamano;

    public void agregar(TuboMonedas valor) {
        NodoTuboMonedas nuevo = new NodoTuboMonedas(valor);
        if (ultimo == null) {
            primero = nuevo;
        } else {
            ultimo.setSiguiente(nuevo);
        }
        ultimo = nuevo;
        tamano++;
    }

    public TuboMonedas obtener(int indice) {
        if (indice < 0 || indice >= tamano) {
            throw new IndexOutOfBoundsException("Indice fuera de la lista: " + indice);
        }

        NodoTuboMonedas actual = primero;
        for (int i = 0; i < indice; i++) {
            actual = actual.getSiguiente();
        }
        return actual.getValor();
    }

    public int tamano() {
        return tamano;
    }
}
