public class Tubo {

    private int valor;
    private Pila<Integer> monedas;

    public Tubo(int valor, int capacidad) {
        this.valor = valor;
        monedas = new Pila<Integer>(capacidad);
    }

    public boolean introducirMoneda() {
        return monedas.apilar(valor);
    }

    public Integer sacarMoneda() {
        return monedas.desapilar();
    }

    public boolean estaLleno() {
        return monedas.estaLlena();
    }

    public boolean estaVacio() {
        return monedas.estaVacia();
    }

    public int getValor() {
        return valor;
    }

    public int getCantidad() {
        return monedas.getCantidad();
    }
}