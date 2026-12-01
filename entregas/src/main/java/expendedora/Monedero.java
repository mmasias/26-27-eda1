package expendedora;

import expendedora.estructuras.Pila;

/**
 * Mantiene una pila independiente por denominación y otra pila temporal
 * para las monedas del pago que todavía no se han confirmado.
 */
public class Monedero {
    private static final int[] VALORES = {5, 10, 20, 50, 100, 200};

    private final Pila<Moneda>[] tubos;
    private final int capacidadPorTubo;
    private final Pila<Moneda> monedasInsertadas;
    private final int[] pendientesPorTipo;

    @SuppressWarnings("unchecked")
    public Monedero(int capacidadPorTubo) {
        if (capacidadPorTubo < 1) {
            throw new IllegalArgumentException("La capacidad debe ser positiva.");
        }
        this.capacidadPorTubo = capacidadPorTubo;
        this.tubos = (Pila<Moneda>[]) new Pila[VALORES.length];
        for (int i = 0; i < tubos.length; i++) {
            tubos[i] = new Pila<>();
        }
        monedasInsertadas = new Pila<>();
        pendientesPorTipo = new int[VALORES.length];
    }

    public boolean insertarMoneda(Moneda moneda) {
        int indice = indiceDe(moneda.getValorCentimos());
        if (tubos[indice].tamanio() + pendientesPorTipo[indice] >= capacidadPorTubo) {
            return false;
        }
        monedasInsertadas.apilar(moneda);
        pendientesPorTipo[indice]++;
        return true;
    }

    public int getSaldoInsertado() {
        int saldo = 0;
        // Se utiliza una pila auxiliar para recorrer sin perder el orden del pago.
        Pila<Moneda> auxiliar = new Pila<>();
        while (!monedasInsertadas.estaVacia()) {
            Moneda moneda = monedasInsertadas.desapilar();
            saldo += moneda.getValorCentimos();
            auxiliar.apilar(moneda);
        }
        while (!auxiliar.estaVacia()) {
            monedasInsertadas.apilar(auxiliar.desapilar());
        }
        return saldo;
    }

    /** Devuelve null si no existe una combinación exacta; no retira monedas en ese caso. */
    public Pila<Moneda> retirarCambio(int cantidadCentimos) {
        if (cantidadCentimos < 0) {
            throw new IllegalArgumentException("El cambio no puede ser negativo.");
        }
        Pila<Moneda> cambio = new Pila<>();
        if (cantidadCentimos == 0) {
            return cambio;
        }

        int totalMonedas = 0;
        for (int i = 0; i < tubos.length; i++) {
            totalMonedas += tubos[i].tamanio();
        }

        int[] valoresMonedas = new int[totalMonedas];
        int posicion = 0;
        for (int i = 0; i < tubos.length; i++) {
            Pila<Moneda> auxiliar = new Pila<>();
            while (!tubos[i].estaVacia()) {
                Moneda moneda = tubos[i].desapilar();
                valoresMonedas[posicion++] = moneda.getValorCentimos();
                auxiliar.apilar(moneda);
            }
            while (!auxiliar.estaVacia()) {
                tubos[i].apilar(auxiliar.desapilar());
            }
        }

        // Programación dinámica 0/1: cada moneda física solo se puede utilizar una vez.
        boolean[][] alcanzable = new boolean[totalMonedas + 1][cantidadCentimos + 1];
        alcanzable[0][0] = true;

        for (int i = 1; i <= totalMonedas; i++) {
            int valor = valoresMonedas[i - 1];
            for (int suma = 0; suma <= cantidadCentimos; suma++) {
                alcanzable[i][suma] = alcanzable[i - 1][suma];
                if (!alcanzable[i][suma] && suma >= valor) {
                    alcanzable[i][suma] = alcanzable[i - 1][suma - valor];
                }
            }
        }

        if (!alcanzable[totalMonedas][cantidadCentimos]) {
            return null;
        }

        int[] cantidadPorTipo = new int[VALORES.length];
        int restante = cantidadCentimos;
        for (int i = totalMonedas; i >= 1; i--) {
            if (!alcanzable[i - 1][restante]) {
                int valor = valoresMonedas[i - 1];
                cantidadPorTipo[indiceDe(valor)]++;
                restante -= valor;
            }
        }

        // Solo se modifican los tubos una vez comprobada la combinación completa.
        for (int i = 0; i < tubos.length; i++) {
            for (int j = 0; j < cantidadPorTipo[i]; j++) {
                cambio.apilar(tubos[i].desapilar());
            }
        }
        return cambio;
    }

    public Pila<Moneda> cancelarPago() {
        Pila<Moneda> devueltas = new Pila<>();
        while (!monedasInsertadas.estaVacia()) {
            Moneda moneda = monedasInsertadas.desapilar();
            devueltas.apilar(moneda);
        }
        limpiarPendientes();
        return devueltas;
    }

    /** Confirma el pago y pasa las monedas aceptadas a sus tubos. */
    public void confirmarPago() {
        while (!monedasInsertadas.estaVacia()) {
            Moneda moneda = monedasInsertadas.desapilar();
            tubos[indiceDe(moneda.getValorCentimos())].apilar(moneda);
        }
        limpiarPendientes();
    }

    public int getCantidadEnTubo(int valorCentimos) {
        return tubos[indiceDe(valorCentimos)].tamanio();
    }

    private void limpiarPendientes() {
        for (int i = 0; i < pendientesPorTipo.length; i++) {
            pendientesPorTipo[i] = 0;
        }
    }

    private int indiceDe(int valor) {
        for (int i = 0; i < VALORES.length; i++) {
            if (VALORES[i] == valor) {
                return i;
            }
        }
        throw new IllegalArgumentException("Denominación no admitida: " + valor);
    }
}
