public final class NodoTuboMonedas {
    private final TuboMonedas valor;
    private NodoTuboMonedas siguiente;

    public NodoTuboMonedas(TuboMonedas valor) {
        this.valor = valor;
    }

    public TuboMonedas getValor() {
        return valor;
    }

    public NodoTuboMonedas getSiguiente() {
        return siguiente;
    }

    public void setSiguiente(NodoTuboMonedas siguiente) {
        this.siguiente = siguiente;
    }
}
