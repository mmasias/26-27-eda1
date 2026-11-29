package entregas.garcíaJacobo;

public class NodoCanal {
    private Canal canal;
    private NodoCanal siguiente;

    public NodoCanal(Canal canal, NodoCanal siguiente) {
        this.canal = canal;
        this.siguiente = siguiente;
    }

    public Canal getCanal() {
        return canal;
    }

    public NodoCanal getSiguiente() {
        return siguiente;
    }

    public void setSiguiente(NodoCanal siguiente) {
        this.siguiente = siguiente;
    }
}
