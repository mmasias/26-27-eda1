public class TuboMonedas {
    private int valorEnCentimos;
    private int capacidadMaxima;
    private Cola monedas;

    public TuboMonedas(int valorEnCentimos, int capacidadMaxima) {
        this.valorEnCentimos = valorEnCentimos;
        this.capacidadMaxima = capacidadMaxima;
        this.monedas = new Cola();
    }

    public int obtenerValorEnCentimos() {
        return valorEnCentimos;
    }

    public int obtenerCapacidadMaxima() {
        return capacidadMaxima;
    }

    public int obtenerCantidad() {
        return monedas.obtenerCantidad();
    }

    public boolean estaLleno() {
        return monedas.obtenerCantidad() >= capacidadMaxima;
    }

    public boolean estaVacio() {
        return monedas.estaVacia();
    }

    public boolean insertarMoneda(Moneda moneda) {
        if (moneda == null || moneda.obtenerValorEnCentimos() != valorEnCentimos) {
            return false;
        }
        if (estaLleno()) {
            return false;
        }
        monedas.encolar(moneda);
        return true;
    }

    public Moneda extraerMoneda() {
        return (Moneda) monedas.desencolar();
    }
}