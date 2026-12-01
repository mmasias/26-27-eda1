public class Monedero {

    public static final int[] VALORES_ADMITIDOS = { 200, 100, 50, 20, 10, 5 };
    public static final int VALOR_NO_ADMITIDO = -1;

    private final TuboMonedas[] tubos = new TuboMonedas[VALORES_ADMITIDOS.length];
    private final Pila<Integer> cajonRecaudacion = new Pila<>();

    public Monedero(int[] capacidadPorValor) {
        for (int indiceTubo = 0; indiceTubo < VALORES_ADMITIDOS.length; indiceTubo++) {
            tubos[indiceTubo] = new TuboMonedas(VALORES_ADMITIDOS[indiceTubo], capacidadPorValor[indiceTubo]);
        }
    }

    public static int buscarIndiceDeValor(int valorEnCentimos) {
        for (int indiceTubo = 0; indiceTubo < VALORES_ADMITIDOS.length; indiceTubo++) {
            if (VALORES_ADMITIDOS[indiceTubo] == valorEnCentimos) {
                return indiceTubo;
            }
        }
        return VALOR_NO_ADMITIDO;
    }

    public static boolean esMonedaValida(int valorEnCentimos) {
        return buscarIndiceDeValor(valorEnCentimos) != VALOR_NO_ADMITIDO;
    }

    public void cargarMonedas(int valorEnCentimos, int cantidadMonedas) {
        for (int monedaCargada = 0; monedaCargada < cantidadMonedas; monedaCargada++) {
            guardarMoneda(valorEnCentimos);
        }
    }

    public boolean guardarMoneda(int valorEnCentimos) {
        TuboMonedas tuboDestino = tubos[buscarIndiceDeValor(valorEnCentimos)];
        if (tuboDestino.estaLleno()) {
            cajonRecaudacion.apilar(valorEnCentimos);
            return false;
        }
        tuboDestino.guardarMoneda();
        return true;
    }

    public int[] calcularDisponibles(int[] insertadasPorValor) {
        int[] disponiblesPorValor = new int[tubos.length];
        for (int indiceTubo = 0; indiceTubo < tubos.length; indiceTubo++) {
            int monedasQueCaben = Math.min(insertadasPorValor[indiceTubo], tubos[indiceTubo].calcularHuecosLibres());
            disponiblesPorValor[indiceTubo] = tubos[indiceTubo].contarMonedas() + monedasQueCaben;
        }
        return disponiblesPorValor;
    }

    public static int[] planificarCambio(int importeCambio, int[] disponiblesPorValor) {
        int[] planCambio = new int[VALORES_ADMITIDOS.length];
        int importeRestante = importeCambio;
        for (int indiceTubo = 0; indiceTubo < VALORES_ADMITIDOS.length; indiceTubo++) {
            int monedasNecesarias = importeRestante / VALORES_ADMITIDOS[indiceTubo];
            int monedasUsadas = Math.min(monedasNecesarias, disponiblesPorValor[indiceTubo]);
            planCambio[indiceTubo] = monedasUsadas;
            importeRestante = importeRestante - monedasUsadas * VALORES_ADMITIDOS[indiceTubo];
        }
        if (importeRestante == 0) {
            return planCambio;
        }
        return null;
    }

    public Pila<Integer> entregarCambio(int[] planCambio) {
        Pila<Integer> bandejaDevolucion = new Pila<>();
        for (int indiceTubo = 0; indiceTubo < tubos.length; indiceTubo++) {
            for (int monedaEntregada = 0; monedaEntregada < planCambio[indiceTubo]; monedaEntregada++) {
                bandejaDevolucion.apilar(tubos[indiceTubo].sacarMoneda());
            }
        }
        return bandejaDevolucion;
    }

    public String describirEstado() {
        String descripcion = "";
        for (int indiceTubo = 0; indiceTubo < tubos.length; indiceTubo++) {
            descripcion = descripcion + Formato.formatearEuros(tubos[indiceTubo].getValorEnCentimos()) + ": "
                    + tubos[indiceTubo].contarMonedas() + "/" + tubos[indiceTubo].getCapacidadMaxima() + "  ";
        }
        return descripcion + "| cajón: " + cajonRecaudacion.contarElementos();
    }
}