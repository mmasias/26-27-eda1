package entregas.BolivarMarcos.Reto006;

class Monedero {

    private static final int[] VALORES = {200, 100, 50, 20, 10, 5};

    private TuboMonedas[] tubos;
    private Pila cajon;

    public Monedero(int capacidadPorTubo) {
        tubos = new TuboMonedas[VALORES.length];
        for (int i = 0; i < VALORES.length; i++) {
            tubos[i] = new TuboMonedas(VALORES[i], capacidadPorTubo);
        }
        cajon = new Pila();
    }

    public boolean esValida(int moneda) {
        return posicionDe(moneda) != -1;
    }

    private int posicionDe(int moneda) {
        for (int i = 0; i < VALORES.length; i++) {
            if (VALORES[i] == moneda) {
                return i;
            }
        }
        return -1;
    }

    public boolean guardar(int moneda) {
        TuboMonedas tubo = tubos[posicionDe(moneda)];
        if (tubo.guardar()) {
            return true;
        }
        cajon.apilar(moneda);
        return false;
    }

    public void cargar(int moneda, int cantidad) {
        for (int i = 0; i < cantidad; i++) {
            guardar(moneda);
        }
    }

    public boolean puedeDarCambio(int importe, Pila monedasQueEntraran) {
        int[] disponibles = contarDisponibles(monedasQueEntraran);
        int restante = importe;
        for (int i = 0; i < VALORES.length; i++) {
            while (restante >= VALORES[i] && disponibles[i] > 0) {
                restante -= VALORES[i];
                disponibles[i]--;
            }
        }
        return restante == 0;
    }

    private int[] contarDisponibles(Pila monedasQueEntraran) {
        int[] disponibles = new int[VALORES.length];
        for (int i = 0; i < VALORES.length; i++) {
            disponibles[i] = tubos[i].getCantidad();
        }

        Pila auxiliar = new Pila();
        while (!monedasQueEntraran.estaVacia()) {
            int moneda = monedasQueEntraran.desapilar();
            int posicion = posicionDe(moneda);
            if (disponibles[posicion] < tubos[posicion].getCapacidad()) {
                disponibles[posicion]++;
            }
            auxiliar.apilar(moneda);
        }
        while (!auxiliar.estaVacia()) {
            monedasQueEntraran.apilar(auxiliar.desapilar());
        }
        return disponibles;
    }

    public Pila darCambio(int importe) {
        Pila cambio = new Pila();
        int restante = importe;
        for (int i = 0; i < VALORES.length; i++) {
            while (restante >= VALORES[i] && !tubos[i].estaVacio()) {
                cambio.apilar(tubos[i].sacar());
                restante -= VALORES[i];
            }
        }
        return cambio;
    }

    public void mostrar() {
        for (int i = 0; i < VALORES.length; i++) {
            System.out.println("   Tubo " + enEuros(VALORES[i]) + ": "
                    + tubos[i].getCantidad() + "/" + tubos[i].getCapacidad());
        }
        System.out.println("   Cajon: " + cajon.getTamano() + " monedas");
    }

    public static String enEuros(int centimos) {
        int centimosSueltos = centimos % 100;
        String relleno = centimosSueltos < 10 ? "0" : "";
        return (centimos / 100) + "," + relleno + centimosSueltos + " EUR";
    }
}
