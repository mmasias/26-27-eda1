public class ListaCanales {

    private NodoCanal primero = null;
    private NodoCanal ultimo = null;
    private int cantidad = 0;

    public void insertarAlFinal(Canal valor) {
        NodoCanal nuevo = new NodoCanal(valor);
        if (this.estaVacia()) {
            this.primero = nuevo;
        } else {
            this.ultimo.setSiguiente(nuevo);
        }
        this.ultimo = nuevo;
        this.cantidad++;
    }

    public NodoCanal getPrimero() {
        return this.primero;
    }

    public boolean estaVacia() {
        return this.cantidad == 0;
    }

    public int cantidad() {
        return this.cantidad;
    }
}
