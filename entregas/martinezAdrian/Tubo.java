public class Tubo {

    private int valorMoneda;
    private int capacidadMaxima;
    private Pila monedas;

    public Tubo(int valorMoneda, int capacidadMaxima) {
        assert valorMoneda > 0 : "El valor de la moneda debe ser positivo";
        assert capacidadMaxima > 0 : "La capacidad del tubo debe ser positiva";
        this.valorMoneda = valorMoneda;
        this.capacidadMaxima = capacidadMaxima;
        this.monedas = new Pila();
    }

    public void meterMoneda() {
        assert !estaLleno() : "El tubo esta lleno";
        monedas.apilar(valorMoneda);
    }

    public int sacarMoneda() {
        assert !estaVacio() : "El tubo esta vacio";
        return monedas.desapilar();
    }

    public boolean estaLleno() {
        return monedas.getCantidad() == capacidadMaxima;
    }

    public boolean estaVacio() {
        return monedas.estaVacia();
    }

    public int getValorMoneda() {
        return valorMoneda;
    }

    public int getCantidad() {
        return monedas.getCantidad();
    }

    public int getCapacidadMaxima() {
        return capacidadMaxima;
    }
}
