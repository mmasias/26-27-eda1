public class NodoMoneda {

    private Moneda valor;
    private NodoMoneda siguiente;

    public NodoMoneda(Moneda valor) {
        this.valor = valor;
        this.siguiente = null;
    }

    public Moneda getValor() {
        return valor;
    }

    public NodoMoneda getSiguiente() {
        return siguiente;
    }

    public void setSiguiente(NodoMoneda siguiente) {
        this.siguiente = siguiente;
    }
}
