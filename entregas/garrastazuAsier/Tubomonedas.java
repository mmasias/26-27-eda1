package entregas.garrastazuAsier;

public class Tubomonedas {


    private double valorMoneda;
    private Pila monedas;
    private int capacidad;

    public void TuboMonedas(double valorMoneda, int capacidad) {
        this.valorMoneda = valorMoneda;
        this.capacidad = capacidad;
        this.monedas = new Pila(capacidad);
    }

    public double getValorMoneda() {
        return valorMoneda;
    }

    public boolean estaLleno() {
        return monedas.getCantidad() >= capacidad;
    }

    public boolean estaVacio() {
        return monedas.estaVacia();
    }

    public void guardarMoneda(Moneda moneda) {

        if (!estaLleno()) {
            monedas.apilar(moneda);
        }
    }

    public Moneda sacarMoneda() {

        if (!monedas.estaVacia()) {
            return (Moneda) monedas.desapilar();
        }

        return null;
    }

    public int getCantidad() {
        return monedas.getCantidad();
    }

}
