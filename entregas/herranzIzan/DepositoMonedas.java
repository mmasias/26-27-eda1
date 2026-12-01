public class DepositoMonedas {

    private int valor;
    private int cantidad;
    private int capacidad;

    public DepositoMonedas(int valor, int capacidad) {
        assert valor > 0;
        assert capacidad > 0;

        this.valor = valor;
        this.capacidad = capacidad;
        this.cantidad = 0;
    }

    public boolean ingresarMoneda() {
        if (estaLleno()) {
            return false;
        }

        cantidad++;
        return true;
    }

    public boolean retirarMoneda() {
        if (estaVacio()) {
            return false;
        }

        cantidad--;
        return true;
    }

    public boolean estaVacio() {
        return cantidad == 0;
    }

    public boolean estaLleno() {
        return cantidad == capacidad;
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
}
