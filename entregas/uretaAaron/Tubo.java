package entregas.uretaAaron;

public class Tubo {
    private int valor;
    private Pila monedas;

    public Tubo(int valor, int capacidad) {
        this.valor = valor;
        this.monedas = new Pila(capacidad);
    }

    public void meterMoneda() {
        assert !estaLleno() : "Error: Tubo lleno";
        monedas.apilar(valor);
    }

    public int sacarMoneda() {
        assert !estaVacio() : "Error: Tubo vacio";
        return (Integer) monedas.desapilar();
    }

    public boolean estaLleno() {
        return monedas.estaLlena();
    }

    public boolean estaVacio() {
        return monedas.estaVacia();
    }

    public int getValor() {
        return valor;
    }

    public int getCantidad() {
        return monedas.getCantidad();
    }
}
