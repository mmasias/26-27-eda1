public class ColaMonedas {

    private NodoMoneda primero = null;
    private NodoMoneda ultimo = null;
    private int cantidad = 0;

    public void encolar(Moneda valor) {
        NodoMoneda nuevo = new NodoMoneda(valor);
        if (this.estaVacia()) {
            this.primero = nuevo;
        } else {
            this.ultimo.setSiguiente(nuevo);
        }
        this.ultimo = nuevo;
        this.cantidad++;
    }

    public Moneda desencolar() {
        if (this.estaVacia()) {
            return null;
        }
        Moneda valor = this.primero.getValor();
        this.primero = this.primero.getSiguiente();
        if (this.primero == null) {
            this.ultimo = null;
        }
        this.cantidad--;
        return valor;
    }

    public Moneda primero() {
        if (this.estaVacia()) {
            return null;
        }
        return this.primero.getValor();
    }

    public boolean estaVacia() {
        return this.cantidad == 0;
    }

    public int cantidad() {
        return this.cantidad;
    }
}
