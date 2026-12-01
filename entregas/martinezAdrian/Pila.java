public class Pila {

    private Nodo cima;
    private int cantidad;

    public Pila() {
        this.cima = null;
        this.cantidad = 0;
    }

    public void apilar(int valor) {
        cima = new Nodo(valor, cima);
        cantidad++;
    }

    public int desapilar() {
        assert !estaVacia() : "No se puede desapilar de una pila vacia";
        int valor = cima.getValor();
        cima = cima.getSiguiente();
        cantidad--;
        return valor;
    }

    public boolean estaVacia() {
        return cima == null;
    }

    public int getCantidad() {
        return cantidad;
    }
}
