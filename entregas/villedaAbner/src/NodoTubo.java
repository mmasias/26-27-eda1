public class NodoTubo {
    private Tubo tubo;
    private NodoTubo siguiente;

    public NodoTubo(Tubo tubo, NodoTubo siguiente) {
        this.tubo = tubo;
        this.siguiente = siguiente;
    }

    public Tubo getTubo() {
        return tubo;
    }

    public NodoTubo getSiguiente() {
        return siguiente;
    }


    public void setSiguiente(NodoTubo siguiente) {
        this.siguiente = siguiente;
    }  
}
