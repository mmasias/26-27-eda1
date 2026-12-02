public final class MaquinaExpendedora {
    private final Lista canales;
    private final ListaTubos tubos;
    private final ListaMonedas cajaRecaudacion;
    private final Pila depositoTemporal;
    private int saldoTemporalCentimos;

    public MaquinaExpendedora() {
        canales = new Lista();
        tubos = new ListaTubos();
        cajaRecaudacion = new ListaMonedas();
        depositoTemporal = new Pila();
    }

    public void agregarCanal(Canal canal) {
        if (canal == null) {
            throw new IllegalArgumentException("El canal no puede ser nulo");
        }
        if (buscarCanal(canal.getCodigo()) != null) {
            throw new IllegalArgumentException("Ya existe el canal " + canal.getCodigo());
        }
        canales.agregar(canal);
    }

    public void agregarTubo(TuboMonedas tubo) {
        if (tubo == null) {
            throw new IllegalArgumentException("El tubo no puede ser nulo");
        }
        if (buscarTubo(tubo.getValorCentimos()) != null) {
            throw new IllegalArgumentException(
                    "Ya existe un tubo para monedas de " + tubo.getValorCentimos() + " centimos");
        }
        tubos.agregar(tubo);
    }

    public void insertarMoneda(int valorCentimos) {
        if (buscarTubo(valorCentimos) == null) {
            throw new IllegalArgumentException(
                    "No se acepta una moneda de " + valorCentimos + " centimos");
        }
        if (saldoTemporalCentimos > Integer.MAX_VALUE - valorCentimos) {
            throw new IllegalStateException("El saldo temporal excede el limite de int");
        }
        depositoTemporal.apilar(valorCentimos);
        saldoTemporalCentimos += valorCentimos;
    }

    public Pila cancelarPago() {
        Pila devueltas = new Pila();
        while (!depositoTemporal.estaVacia()) {
            devueltas.apilar(depositoTemporal.desapilar());
        }
        saldoTemporalCentimos = 0;
        return devueltas;
    }

    public ResultadoVenta vender(int codigoCanal) {
        Canal canal = buscarCanal(codigoCanal);
        Pila cambioEntregado = new Pila();
        if (canal == null) {
            return resultado(EstadoVenta.CANAL_INEXISTENTE, null, 0, cambioEntregado);
        }
        if (!canal.tieneStock()) {
            return resultado(EstadoVenta.SIN_STOCK, null, 0, cambioEntregado);
        }
        if (saldoTemporalCentimos == 0) {
            return resultado(EstadoVenta.SIN_PAGO, null, 0, cambioEntregado);
        }
        if (saldoTemporalCentimos < canal.getPrecioCentimos()) {
            return resultado(EstadoVenta.SALDO_INSUFICIENTE, null, 0, cambioEntregado);
        }

        int cambioCentimos = saldoTemporalCentimos - canal.getPrecioCentimos();
        int[] monedasPlanificadas = simularCambio(cambioCentimos);
        if (monedasPlanificadas == null) {
            return resultado(EstadoVenta.SIN_CAMBIO_EXACTO, null, 0, cambioEntregado);
        }

        transferirDepositoATubosOCaja();
        for (int i = 0; i < monedasPlanificadas.length; i++) {
            TuboMonedas tubo = tubos.obtener(i);
            for (int j = 0; j < monedasPlanificadas[i]; j++) {
                cambioEntregado.apilar(tubo.extraerMoneda());
            }
        }
        Producto productoEntregado = canal.desencolar();
        return resultado(EstadoVenta.EXITOSA, productoEntregado,
                cambioCentimos, cambioEntregado);
    }

    public int getSaldoTemporalCentimos() {
        return saldoTemporalCentimos;
    }

    public int getCantidadEnCaja() {
        return cajaRecaudacion.tamano();
    }

    public int getMonedaEnCaja(int indice) {
        return cajaRecaudacion.obtener(indice);
    }

    private ResultadoVenta resultado(EstadoVenta estado, Producto producto, int cambioCentimos,
                                     Pila monedasCambio) {
        return new ResultadoVenta(estado, producto, cambioCentimos, monedasCambio);
    }

    private void transferirDepositoATubosOCaja() {
        while (!depositoTemporal.estaVacia()) {
            int valorCentimos = depositoTemporal.desapilar();
            TuboMonedas tubo = buscarTubo(valorCentimos);
            if (!tubo.agregarMoneda()) {
                cajaRecaudacion.agregar(valorCentimos);
            }
        }
        saldoTemporalCentimos = 0;
    }

    private int[] simularCambio(int cambioCentimos) {
        int[] cantidadesPorTubo = new int[tubos.tamano()];
        if (cambioCentimos == 0) {
            return cantidadesPorTubo;
        }

        long valorDisponible = 0;
        for (int i = 0; i < tubos.tamano(); i++) {
            TuboMonedas tubo = tubos.obtener(i);
            valorDisponible += (long) tubo.getValorCentimos() * tubo.getCantidad();
        }
        if (valorDisponible < cambioCentimos) {
            return null;
        }

        Plan[] planes = new Plan[cambioCentimos + 1];
        planes[0] = new Plan(null, -1, 0);

        for (int indiceTubo = 0; indiceTubo < tubos.tamano(); indiceTubo++) {
            TuboMonedas tubo = tubos.obtener(indiceTubo);
            int monedasRestantes = Math.min(
                    tubo.getCantidad(), cambioCentimos / tubo.getValorCentimos());
            int tamanoLote = 1;

            while (monedasRestantes > 0) {
                int monedasEnLote = Math.min(tamanoLote, monedasRestantes);
                long valorLote = (long) monedasEnLote * tubo.getValorCentimos();
                if (valorLote <= cambioCentimos) {
                    for (int suma = cambioCentimos; suma >= valorLote; suma--) {
                        int sumaAnterior = suma - (int) valorLote;
                        if (planes[suma] == null && planes[sumaAnterior] != null) {
                            planes[suma] = new Plan(
                                    planes[sumaAnterior], indiceTubo, monedasEnLote);
                        }
                    }
                }
                monedasRestantes -= monedasEnLote;
                if (tamanoLote <= Integer.MAX_VALUE / 2) {
                    tamanoLote *= 2;
                } else {
                    tamanoLote = monedasRestantes;
                }
            }
        }

        if (planes[cambioCentimos] == null) {
            return null;
        }
        for (Plan plan = planes[cambioCentimos]; plan.anterior != null;
             plan = plan.anterior) {
            cantidadesPorTubo[plan.indiceTubo] += plan.cantidadMonedas;
        }
        return cantidadesPorTubo;
    }

    private Canal buscarCanal(int codigo) {
        for (int i = 0; i < canales.tamano(); i++) {
            Canal canal = canales.obtener(i);
            if (canal.getCodigo() == codigo) {
                return canal;
            }
        }
        return null;
    }

    private TuboMonedas buscarTubo(int valorCentimos) {
        for (int i = 0; i < tubos.tamano(); i++) {
            TuboMonedas tubo = tubos.obtener(i);
            if (tubo.getValorCentimos() == valorCentimos) {
                return tubo;
            }
        }
        return null;
    }

    private static final class Plan {
        private final Plan anterior;
        private final int indiceTubo;
        private final int cantidadMonedas;

        private Plan(Plan anterior, int indiceTubo, int cantidadMonedas) {
            this.anterior = anterior;
            this.indiceTubo = indiceTubo;
            this.cantidadMonedas = cantidadMonedas;
        }
    }
}
