package entregas.BolivarMarcos.Reto006;

class TuboMonedas {

    private int valor;
    private int capacidad;
    private Pila monedas;

    public TuboMonedas(int valor, int capacidad) {
        this.valor = valor;
        this.capacidad = capacidad;
        this.monedas = new Pila();
    }

    public boolean guardar() {
        if (estaLleno()) {
            return false;
        }
        monedas.apilar(valor);
        return true;
    }

    public int sacar() {
        return monedas.desapilar();
    }

    public boolean estaLleno() {
        return monedas.getTamano() == capacidad;
    }

    public boolean estaVacio() {
        return monedas.estaVacia();
    }

    public int getCantidad() {
        return monedas.getTamano();
    }

    public int getCapacidad() {
        return capacidad;
    }

    public int getValor() {
        return valor;
    }
}
