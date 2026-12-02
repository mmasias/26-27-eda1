public class Tubo {
    private Pila tubo;
    private int valorMoneda;
    private final int CAPACIDAD_MAXIMA = 20;

    public Tubo(int valorMoneda){
        tubo = new Pila();
        this.valorMoneda = valorMoneda;
    }
}
    