public class Tubo {
    private int valor;
    private int capacidad;
    private Pila<Integer> monedas;

    public Tubo(int valor, int capacidad) {
        this.valor = valor;
        this.capacidad = capacidad;
        monedas = new Pila<>();
    }

    public boolean estaLleno() {
        return monedas.tamaño() == capacidad;
    }

    public void guardar() {
        assert !estaLleno();
        monedas.apilar(valor);
    }

    public int sacar() {
        return monedas.desapilar();
    }

    public int cantidad() {
        return monedas.tamaño();
    }

    public int getValor() {
        return valor;
    }

    public int getCapacidad() {
        return capacidad;
    }
}
