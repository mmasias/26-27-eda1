package entregas.garrastazuAsier;

public class Saldo {

    private Pila monedas;

    public Saldo(int capacidad) {
        monedas = new Pila(capacidad);
    }

    public void insertarMoneda(Moneda moneda) {
        monedas.apilar(moneda);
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

    public void devolverSaldo() {

        while (!monedas.estaVacia()) {
            Moneda moneda = (Moneda) monedas.desapilar();

            System.out.println("Devolviendo " + moneda);
        }
    }

    public boolean estaVacio() {
        return monedas.estaVacia();
    }

}
