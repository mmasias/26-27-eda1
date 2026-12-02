public class Tubo {
    private Pila tubo;
    private int valorMoneda;
    private final int CAPACIDAD_MAXIMA = 20;
    private int contador;

    public Tubo(int valorMoneda) {
        tubo = new Pila();
        this.valorMoneda = valorMoneda;
        contador = 0;
    }

    public void meterMoneda(int valor) {
        tubo.apilar(valor);
        contador++;
    }

    public int sacarMoneda() {
        contador--;
        return tubo.desapilar();
    }

    public int obtenerCantidad() {
        return contador;
    }

    public int valorMoneda() {
        return valorMoneda;
    }

    public boolean estaLleno() {
        return contador == CAPACIDAD_MAXIMA;
        
    }

    public boolean estaVacio() {
    return contador == 0;
}
}