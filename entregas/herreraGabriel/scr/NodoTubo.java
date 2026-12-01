public class NodoTubo {

    private Tubo valor;
    private NodoTubo siguiente;

    public NodoTubo(Tubo valor) {
        this.valor = valor;
        this.siguiente = null;
    }

    public Tubo getValor() {
        return valor;
    }

    public NodoTubo getSiguiente() {
        return siguiente;
    }

    public void setSiguiente(NodoTubo siguiente) {
        this.siguiente = siguiente;
    }
}
