public final class TuboMonedas {
    private final Moneda moneda;
    private final int capacidad;
    private final Pila<Moneda> monedas = new Pila<>();

    public TuboMonedas(Moneda moneda, int capacidad) {
        if (moneda == null || capacidad < 0) {
            throw new IllegalArgumentException("El tubo necesita moneda y capacidad no negativa.");
        }
        this.moneda = moneda;
        this.capacidad = capacidad;
    }

    public Moneda moneda() {
        return moneda;
    }

    public int cantidad() {
        return monedas.cantidad();
    }

    public int capacidad() {
        return capacidad;
    }

    public boolean puedeAceptar() {
        return cantidad() < capacidad;
    }

    public boolean ingresar(Moneda nueva) {
        if (nueva != moneda || !puedeAceptar()) {
            return false;
        }
        monedas.apilar(nueva);
        return true;
    }

    public Moneda sacar() {
        assert cantidad() > 0;
        return monedas.desapilar();
    }
}
