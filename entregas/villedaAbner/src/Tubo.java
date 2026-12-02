public class Tubo {
    private Pila tubo;
    private int valorMoneda;
    private final int CAPACIDAD_MAXIMA = 20;
    private int contador;

    public Tubo(int valorMoneda){
        tubo = new Pila();
        this.valorMoneda = valorMoneda;
        contador = 0;
    }

    

    public boolean estaLleno(){
        return contador == CAPACIDAD_MAXIMA;
    }
}