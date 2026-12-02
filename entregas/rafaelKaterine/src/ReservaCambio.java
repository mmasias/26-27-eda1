public class ReservaCambio {

    private Pila<Moneda> monedas2;
    private Pila<Moneda> monedas1;
    private Pila<Moneda> monedas50;
    private Pila<Moneda> monedas20;
    private Pila<Moneda> monedas10;
    private Pila<Moneda> monedas5;

    private int[] valores = {200, 100, 50, 20, 10, 5};
    private int capacidad;

    public ReservaCambio(int capacidad) {
        this.capacidad = capacidad;

        monedas2 = new Pila<>();
        monedas1 = new Pila<>();
        monedas50 = new Pila<>();
        monedas20 = new Pila<>();
        monedas10 = new Pila<>();
        monedas5 = new Pila<>();
    }

    private Pila<Moneda> obtenerPila(int posicion) {
        switch (posicion) {
            case 0: return monedas2;
            case 1: return monedas1;
            case 2: return monedas50;
            case 3: return monedas20;
            case 4: return monedas10;
            default: return monedas5;
        }
    }

    private int buscarPosicion(int valor) {
        for (int i = 0; i < valores.length; i++) {
            if (valores[i] == valor) {
                return i;
            }
        }

        return -1;
    }

    public boolean guardar(Moneda moneda) {
        int posicion = buscarPosicion(moneda.getValor());

        if (posicion == -1) {
            return false;
        }

        Pila<Moneda> pila = obtenerPila(posicion);

        if (pila.cantidad() >= capacidad) {
            return false;
        }

        pila.apilar(moneda);
        return true;
    }

    public boolean hayEspacio(int valor, int pendientes) {
        int posicion = buscarPosicion(valor);

        if (posicion == -1) {
            return false;
        }

        return obtenerPila(posicion).cantidad()
                + pendientes < capacidad;
    }

    public Pila<Moneda> devolverCambio(int importe) {

        if (importe < 0 || importe % 5 != 0) {
            return null;
        }

        int[] disponibles = new int[6];

        for (int i = 0; i < 6; i++) {
            disponibles[i] = obtenerPila(i).cantidad();
        }

        // Posibles combinaciones usando las monedas disponibles.
        boolean[][] posible =
                new boolean[7][importe + 1];

        posible[6][0] = true;

        // Calculamos las combinaciones posibles.
        for (int i = 5; i >= 0; i--) {

            int valor = valores[i];

            for (int cantidad = 0;
                 cantidad <= importe;
                 cantidad++) {

                for (int usadas = 0;
                     usadas <= disponibles[i]
                     && usadas * valor <= cantidad;
                     usadas++) {

                    int restante = cantidad - usadas * valor;

                    if (posible[i + 1][restante]) {
                        posible[i][cantidad] = true;
                        break;
                    }
                }
            }
        }

        // No hay cambio exacto.
        if (!posible[0][importe]) {
            return null;
        }

        Pila<Moneda> cambio = new Pila<>();
        int restante = importe;

        // Elegimos primero las monedas de mayor valor.
        for (int i = 0; i < 6; i++) {

            int valor = valores[i];

            for (int usadas = disponibles[i];
                 usadas >= 0;
                 usadas--) {

                int nuevoRestante = restante - usadas * valor;

                if (nuevoRestante >= 0
                        && posible[i + 1][nuevoRestante]) {

                    for (int j = 0; j < usadas; j++) {
                        Moneda moneda =
                                obtenerPila(i).desapilar();

                        cambio.apilar(moneda);
                    }

                    restante = nuevoRestante;
                    break;
                }
            }
        }

        return cambio;
    }
}