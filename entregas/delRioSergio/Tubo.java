public class Tubo {
    private int valor;
    private int capacidad;
    private Pila<Moneda> monedas;
    private int cantidad;

    public Tubo(int valor, int capacidad) {
        this.valor = valor;
        this.capacidad = capacidad;
        monedas = new Pila<>();
        cantidad = 0;
    }

    public void meter(Moneda moneda) {
        assert !estaLleno();
        assert moneda.getValor() == valor;
        monedas.apilar(moneda);
        cantidad++;
    }

    public Moneda sacar() {
        assert !estaVacio();
        cantidad--;
        return monedas.desapilar();
    }

    public boolean estaLleno() {
        return cantidad == capacidad;
    }

    public boolean estaVacio() {
        return monedas.estaVacia();
    }

    public int getValor() {
        return valor;
    }

    public int getCantidad() {
        return cantidad;
    }

    @Override
    public String toString() {
        return Moneda.nombre(valor) + "=" + cantidad + "/" + capacidad;
    }
}
