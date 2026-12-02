package entregas;

public class Tubo {
    private final int valor;
    private final int capacidad;
    private Pila<Moneda> monedas;

    public Tubo(int valor, int capacidad) {
        this.valor = valor;
        this.capacidad = capacidad;
        this.monedas = new Pila<>();
    }

    public void guardar(Moneda moneda) {
        assert moneda.getValor() == valor && !estaLleno();
        monedas.apilar(moneda);
    }

    public Moneda sacar() {
        assert cantidad() > 0;
        return monedas.desapilar();
    }

    public boolean estaLleno() {
        return monedas.tamano() == capacidad;
    }

    public int huecos() {
        return capacidad - monedas.tamano();
    }

    public int cantidad() {
        return monedas.tamano();
    }

    public int getValor() {
        return valor;
    }

    @Override
    public String toString() {
        return new Moneda(valor) + ": " + cantidad() + "/" + capacidad;
    }
}
