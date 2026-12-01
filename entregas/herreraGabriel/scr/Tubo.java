public class Tubo {

    private int valor;
    private int capacidad;
    private ColaMonedas monedas;

    public Tubo(int valor, int capacidad) {
        this.valor = valor;
        this.capacidad = capacidad;
        this.monedas = new ColaMonedas();
    }

    public boolean meter(Moneda moneda) {
        if (estaLleno() || moneda.getValor() != valor) {
            return false;
        }
        monedas.encolar(moneda);
        return true;
    }

    public Moneda soltar() {
        return monedas.desencolar();
    }

    public boolean estaLleno() {
        return monedas.cantidad() >= capacidad;
    }

    public int cantidad() {
        return monedas.cantidad();
    }

    public int getValor() {
        return valor;
    }
}
