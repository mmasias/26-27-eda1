public final class NodoMoneda {
    private final int valorCentimos;
    private NodoMoneda siguiente;

    public NodoMoneda(int valorCentimos) {
        this.valorCentimos = valorCentimos;
    }

    public int getValorCentimos() {
        return valorCentimos;
    }

    public NodoMoneda getSiguiente() {
        return siguiente;
    }

    public void setSiguiente(NodoMoneda siguiente) {
        this.siguiente = siguiente;
    }
}
