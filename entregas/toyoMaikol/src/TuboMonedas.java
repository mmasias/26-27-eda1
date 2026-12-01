public final class TuboMonedas {
    private final int valorCentimos;
    private final int capacidad;
    private final Pila monedas;

    public TuboMonedas(int valorCentimos, int capacidad) {
        if (valorCentimos <= 0) {
            throw new IllegalArgumentException("El valor de la moneda debe ser positivo");
        }
        if (capacidad <= 0) {
            throw new IllegalArgumentException("La capacidad debe ser positiva");
        }
        this.valorCentimos = valorCentimos;
        this.capacidad = capacidad;
        this.monedas = new Pila();
    }

    public boolean agregarMoneda() {
        if (monedas.tamano() >= capacidad) {
            return false;
        }
        monedas.apilar(valorCentimos);
        return true;
    }

    public int extraerMoneda() {
        return monedas.desapilar();
    }

    public int getValorCentimos() {
        return valorCentimos;
    }

    public int getCapacidad() {
        return capacidad;
    }

    public int getCantidad() {
        return monedas.tamano();
    }

    public boolean tieneMonedas() {
        return !monedas.estaVacia();
    }
}
