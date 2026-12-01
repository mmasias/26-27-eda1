public class MaquinaExpendedora {
    private static final int[] VALORES = { 200, 100, 50, 20, 10, 5 };

    private final ListaColumna estructura;
    private final ColaMonedas[] tubosCambio;
    private int saldoActualCentimos;
    private int cajonReboseCentimos;

    public MaquinaExpendedora(int capacidadPorTubo) {
        this.estructura = new ListaColumna();
        this.tubosCambio = new ColaMonedas[VALORES.length];
        for (int i = 0; i < VALORES.length; i++) {
            this.tubosCambio[i] = new ColaMonedas(capacidadPorTubo);
        }
        this.saldoActualCentimos = 0;
        this.cajonReboseCentimos = 0;
    }

    public void agregarFila(ListaFilas fila) {
        estructura.agregarFila(fila);
    }

    public void cargarCambioInicial(int valorCentimos, int cantidad) {
        ColaMonedas tubo = obtenerTubo(valorCentimos);
        if (tubo == null) {
            return;
        }
        for (int i = 0; i < cantidad; i++) {
            if (tubo.estaLleno()) {
                cajonReboseCentimos += valorCentimos;
            } else {
                tubo.encolar(valorCentimos);
            }
        }
    }

    public void insertarMoneda(int valorCentimos) {
        if (obtenerTubo(valorCentimos) == null) {
            System.out.println("Moneda no válida: " + formatearEuros(valorCentimos));
            return;
        }
        saldoActualCentimos += valorCentimos;
        System.out.println("Saldo: " + formatearEuros(saldoActualCentimos));
    }

    public void seleccionarProducto(int codigo) {
        HuecoProducto canal = estructura.buscarCandidato(codigo);

        if (canal == null) {
            System.out.println("Código no existe. Saldo: " + formatearEuros(saldoActualCentimos));
            return;
        }

        if (!canal.tieneStock()) {
            System.out
                    .println("Sin stock (" + canal.getProducto() + "). Saldo: " + formatearEuros(saldoActualCentimos));
            return;
        }

        int precio = canal.getPrecio();

        if (saldoActualCentimos < precio) {
            System.out.println("Faltan " + formatearEuros(precio - saldoActualCentimos));
            return;
        }

        int cambioNecesario = saldoActualCentimos - precio;

        int[] disponibles = obtenerStockTubos();
        int[] planCambio = calcularPlanMinimoMonedas(cambioNecesario, disponibles);
        if (planCambio == null) {
            System.out.println("Sin cambio exacto. Cancelando.");
            cancelarOperacion();
            return;
        }

        ingresarImporteEnTubos(precio);

        String unidad = canal.vender();
        System.out.println("Dispensado: " + canal.getProducto() + " (" + unidad + ")");

        entregarMonedasDesdeTubos(cambioNecesario, planCambio, "Cambio");

        saldoActualCentimos = 0;
    }

    public void cancelarOperacion() {
        if (saldoActualCentimos == 0) {
            System.out.println("Sin saldo.");
            return;
        }

        int[] disponibles = obtenerStockTubos();
        int[] planDevolucion = calcularPlanMinimoMonedas(saldoActualCentimos, disponibles);
        if (planDevolucion == null) {
            System.out.println("No hay cambio suficiente para devolver " + formatearEuros(saldoActualCentimos));
            return;
        }

        entregarMonedasDesdeTubos(saldoActualCentimos, planDevolucion, "Devuelto");
        saldoActualCentimos = 0;
    }

    private void ingresarImporteEnTubos(int importeCentimos) {
        int restante = importeCentimos;
        for (int i = 0; i < VALORES.length && restante > 0; i++) {
            while (restante >= VALORES[i]) {
                if (tubosCambio[i].estaLleno()) {
                    cajonReboseCentimos += VALORES[i];
                } else {
                    tubosCambio[i].encolar(VALORES[i]);
                }
                restante -= VALORES[i];
            }
        }
    }

    private void entregarMonedasDesdeTubos(int importeTotal, int[] plan, String etiqueta) {
        if (importeTotal == 0) {
            System.out.println(etiqueta + ": 0,00 €");
            return;
        }
        int totalMonedas = 0;
        for (int i = 0; i < plan.length; i++) {
            totalMonedas += plan[i];
        }
        System.out.print(etiqueta + " " + formatearEuros(importeTotal) + " (" + totalMonedas + " monedas): ");
        for (int i = 0; i < VALORES.length; i++) {
            for (int c = 0; c < plan[i]; c++) {
                int monedaDevuelta = tubosCambio[i].desencolar();
                System.out.print(formatearEuros(monedaDevuelta) + " ");
            }
        }
        System.out.println();
    }

    private int[] obtenerStockTubos() {
        int[] stock = new int[VALORES.length];
        for (int i = 0; i < VALORES.length; i++) {
            stock[i] = tubosCambio[i].getStock();
        }
        return stock;
    }

    private int[] calcularPlanMinimoMonedas(int objetivoCentimos, int[] stockDisponible) {
        int[] plan = new int[VALORES.length];
        int restante = objetivoCentimos;

        for (int i = 0; i < VALORES.length; i++) {
            while (restante >= VALORES[i] && stockDisponible[i] > plan[i]) {
                restante -= VALORES[i];
                plan[i]++;
            }
        }
        return (restante == 0) ? plan : null;
    }

    private ColaMonedas obtenerTubo(int valorCentimos) {
        for (int i = 0; i < VALORES.length; i++) {
            if (VALORES[i] == valorCentimos) {
                return tubosCambio[i];
            }
        }
        return null;
    }

    private String formatearEuros(int centimos) {
        int euros = centimos / 100;
        int resto = centimos % 100;
        return euros + "," + (resto < 10 ? "0" : "") + resto + " €";
    }
}