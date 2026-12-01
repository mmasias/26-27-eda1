package entregas.garrastazuAsier;


    private double valorMoneda;
    private Pila monedas;
    private int capacidad;

    public TuboMonedas(double valorMoneda, int capacidad) {
        this.valorMoneda = valorMoneda;
        this.capacidad = capacidad;
        this.monedas = new Pila(capacidad);
    }

    public double getValorMoneda() {
        return valorMoneda;
    }

    public boolean estaLleno() {
        return monedas.estaLlena();
    }

    public boolean estaVacio() {
        return monedas.estaVacia();
    }

    public boolean guardarMoneda(Moneda moneda) {

        if (estaLleno()) {
            return false;
        }

        monedas.apilar(moneda);
        return true;
    }

    public Moneda sacarMoneda() {
        return (Moneda) monedas.desapilar();
    }

    public int getCantidad() {
        return monedas.getCantidad();
    }
