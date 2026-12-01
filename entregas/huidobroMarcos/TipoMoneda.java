package entregas.huidobroMarcos;

public class TipoMoneda {

    private int valor;
    private int cantidad;
    private int capacidad;

    public TipoMoneda(int valor, int capacidad) {
        this.valor = valor;
        this.capacidad = capacidad;
        this.cantidad = 0;
    }

    public int getValor() {
        return valor;
    }

    public int getCantidad() {
        return cantidad;
    }

    public int getCapacidad() {
        return capacidad;
    }

    public boolean estaLlena() {
        return cantidad >= capacidad;
    }

    public boolean hayMonedas(int cantidad) {
        return this.cantidad >= cantidad;
    }

    public void agregarMoneda() {
        if (!estaLlena()) {
            cantidad++;
        }
    }

    public void quitarMonedas(int cantidad) {
        if (cantidad <= this.cantidad && cantidad >= 0) {
            this.cantidad -= cantidad;
        }
    }
}
