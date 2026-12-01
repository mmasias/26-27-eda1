public class PilaMonedas {

    private NodoMoneda tope = null;
    private int cantidad = 0;

    public void apilar(Moneda valor) {
        NodoMoneda nuevo = new NodoMoneda(valor);
        nuevo.setSiguiente(this.tope);
        this.tope = nuevo;
        this.cantidad++;
    }

    public Moneda desapilar() {
        if (this.estaVacia()) {
            return null;
        }
        Moneda valor = this.tope.getValor();
        this.tope = this.tope.getSiguiente();
        this.cantidad--;
        return valor;
    }

    public Moneda cima() {
        if (this.estaVacia()) {
            return null;
        }
        return this.tope.getValor();
    }

    public boolean estaVacia() {
        return this.cantidad == 0;
    }

    public int cantidad() {
        return this.cantidad;
    }
}
