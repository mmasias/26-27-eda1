package entregas.garrastazuAsier;

public class Saldo {

    private Pila monedas;

    public Saldo(int capacidad) {
        monedas = new Pila(capacidad);
    }

    public boolean insertarMoneda(Moneda moneda) {
        if (monedas.estaLlena()) {
            return false;
        }

        monedas.apilar(moneda);
        return true;
    }

    public double calcularTotal() {

        double total = 0;

        Pila temporal = new Pila(monedas.getCantidad());

        while (!monedas.estaVacia()) {
            Moneda moneda = (Moneda) monedas.desapilar();

            total += moneda.getValor();
            temporal.apilar(moneda);
        }

        while (!temporal.estaVacia()) {
            monedas.apilar(temporal.desapilar());
        }

        return total;
    }

    public Moneda sacarMoneda() {
        return (Moneda) monedas.desapilar();
    }

    public boolean estaVacio() {
        return monedas.estaVacia();
    }

    public void devolverSaldo() {

        while (!monedas.estaVacia()) {
            Moneda moneda = sacarMoneda();

            System.out.println("Devolviendo " + moneda);
        }
    }
}