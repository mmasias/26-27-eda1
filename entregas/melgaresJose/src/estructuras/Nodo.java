package estructuras;

class Nodo {
    private String valor;
    private Nodo siguiente;

    public Nodo(String valor, Nodo siguiente) {
        this.valor = valor;
        this.siguiente = siguiente;
    }

    public String getValor() {
        return valor;
    }

    public Nodo getSiguiente() {
        return siguiente;
    }

    public void setSiguiente(Nodo siguiente) {
        this.siguiente = siguiente;
    }
}