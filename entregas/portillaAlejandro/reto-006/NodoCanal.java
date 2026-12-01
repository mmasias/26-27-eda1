
public class NodoCanal {

    private Canal canal;
    private NodoCanal siguiente;

    public NodoCanal(Canal canal) {
        this.canal = canal;
        this.siguiente = null;
    }

    public Canal getCanal() {
        return canal;
    }

    public void setCanal(Canal canal) {
        this.canal = canal;
    }

    public NodoCanal getSiguiente() {
        return siguiente;
    }

    public void setSiguiente(NodoCanal siguiente) {
        this.siguiente = siguiente;
    }
}
