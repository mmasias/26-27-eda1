package entregas.garrastazuAsier;
public class Main {

    public static void main(String[] args) {

        Pila monedas = new Pila(5);

        monedas.apilar("Moneda 1 €");
        monedas.apilar("Moneda 2 €");
        monedas.apilar("Moneda 50 céntimos");

        System.out.println("Monedas en la pila: " + monedas.getCantidad());

        System.out.println("Sacamos: " + monedas.desapilar());
        System.out.println("Sacamos: " + monedas.desapilar());

        System.out.println("Monedas restantes: " + monedas.getCantidad());
    }
}

