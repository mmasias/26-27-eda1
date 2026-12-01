public class PilaMonedas {

    private Nodo tope;
    private int saldo;

    private static class Nodo {
        int valor;
        Nodo siguiente;

        Nodo(int valor, Nodo siguiente) {
            this.valor = valor;
            this.siguiente = siguiente;
        }
    }

    public PilaMonedas() {
        tope = null;
        saldo = 0;
    }

    public void apilar(int valor) {
        tope = new Nodo(valor, tope);
        saldo += valor;
    }

    public int desapilar() {
        assert !estaVacia() :
            "No se puede desapilar una pila vacia";

        int valor = tope.valor;
        tope = tope.siguiente;
        saldo -= valor;

        return valor;
    }

    public boolean estaVacia() {
        return tope == null;
    }

    public int getSaldo() {
        return saldo;
    }
}

