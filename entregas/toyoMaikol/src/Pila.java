public final class Pila {
    private NodoMoneda cima;
    private int tamano;

    public void apilar(int valorCentimos) {
        NodoMoneda nueva = new NodoMoneda(valorCentimos);
        nueva.setSiguiente(cima);
        cima = nueva;
        tamano++;
    }

    public int desapilar() {
        if (cima == null) {
            throw new IllegalStateException("No se puede desapilar una pila vacia");
        }
        int valor = cima.getValorCentimos();
        cima = cima.getSiguiente();
        tamano--;
        return valor;
    }

    public int consultarCima() {
        if (cima == null) {
            throw new IllegalStateException("La pila esta vacia");
        }
        return cima.getValorCentimos();
    }

    public int tamano() {
        return tamano;
    }

    public boolean estaVacia() {
        return tamano == 0;
    }

    public Pila copia() {
        Pila auxiliar = new Pila();
        Pila copia = new Pila();
        for (NodoMoneda actual = cima; actual != null; actual = actual.getSiguiente()) {
            auxiliar.apilar(actual.getValorCentimos());
        }
        while (!auxiliar.estaVacia()) {
            copia.apilar(auxiliar.desapilar());
        }
        return copia;
    }

}
