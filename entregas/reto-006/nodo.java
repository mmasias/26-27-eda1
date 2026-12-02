public class nodo {
    private int valor;
    private nodo siguiente;

    public nodo(int valor, nodo siguiente) {
        this.valor = valor;
        this.siguiente = siguiente;
    }

    public int getvalor() {
        return valor;
    }

    public nodo getsiguiente() {
        return siguiente;
    }

    public void setsiguiente(nodo siguiente) {
        this.siguiente = siguiente;
    }
}