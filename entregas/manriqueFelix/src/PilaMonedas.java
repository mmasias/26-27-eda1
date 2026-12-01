public class PilaMonedas {
    private class Nodo {
        int valor;
        Nodo siguiente;

        Nodo(int valor, Nodo siguiente) {
            this.valor = valor;
            this.siguiente = siguiente;
        }
    }

    private Nodo cima;
    private int cantidad;
    private int capacidadMaxima;

    public PilaMonedas(int capacidadMaxima) {
        this.cima = null;
        this.cantidad = 0;
        this.capacidadMaxima = capacidadMaxima;
    }

    public boolean apilar(int valor) {
        if (this.estaLlena()) {
            return false;
        }
        this.cima = new Nodo(valor, this.cima);
        this.cantidad++;
        return true;
    }

    public int desapilar() {
        if (this.estaVacia()) {
            return -1;
        }
        int valor = this.cima.valor;
        this.cima = this.cima.siguiente;
        this.cantidad--;
        return valor;
    }

    public boolean estaVacia() {
        return this.cima == null;
    }

    public boolean estaLlena() {
        return this.capacidadMaxima > 0 && this.cantidad >= this.capacidadMaxima;
    }

    public int getCantidad() {
        return this.cantidad;
    }

    public int getCapacidadMaxima() {
        return this.capacidadMaxima;
    }
}