
public class TuboMonedas {

    private final int valorEnCentimos;
    private final int capacidadMaxima;
    private final Pila<Integer> monedas = new Pila<>();

    public TuboMonedas(int valorEnCentimos, int capacidadMaxima) {
        this.valorEnCentimos = valorEnCentimos;
        this.capacidadMaxima = capacidadMaxima;
    }

    public boolean estaLleno() {
        return monedas.contarElementos() >= capacidadMaxima;
    }

    public int calcularHuecosLibres() {
        return capacidadMaxima - monedas.contarElementos();
    }

    public void guardarMoneda() {
        monedas.apilar(valorEnCentimos);
    }

    public Integer sacarMoneda() {
        return monedas.desapilar();
    }

    public int contarMonedas() {
        return monedas.contarElementos();
    }

    public int getValorEnCentimos() {
        return valorEnCentimos;
    }

    public int getCapacidadMaxima() {
        return capacidadMaxima;
    }
}