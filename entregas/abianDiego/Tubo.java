public class Tubo {

    private int moneda;
    private int capacidad;
    private int cantidad;
    private Pila monedas;

    public Tubo(int moneda, int capacidad) {
        this.moneda = moneda;
        this.capacidad = capacidad;
        cantidad = 0;
        monedas = new Pila();
    }

    public void guardarMoneda() {
        assert !estaLleno();
        monedas.apilar(moneda);
        cantidad++;
    }

    public int sacarMoneda() {
        assert !estaVacio();
        cantidad--;
        return monedas.desapilar();
    }

    public boolean estaLleno() {
        return cantidad == capacidad;
    }

    public boolean estaVacio() {
        return cantidad == 0;
    }

    public int getMoneda() {
        return moneda;
    }

    public int getCantidad() {
        return cantidad;
    }
}
