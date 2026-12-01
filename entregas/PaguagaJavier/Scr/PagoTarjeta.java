public class PagoTarjeta {
    public static final String ESTADO_PENDIENTE = "pendiente";
    public static final String ESTADO_APROBADO = "aprobado";
    public static final String ESTADO_RECHAZADO = "rechazado";
    public static final String ESTADO_TIEMPO_AGOTADO = "tiempo_agotado";

    private int codigoPrimeraConfirmacion;
    private int codigoSegundaConfirmacion;
    private int importeEnCentimos;
    private String estado;

    public PagoTarjeta(int codigoPrimeraConfirmacion, int codigoSegundaConfirmacion, int importeEnCentimos) {
        this.codigoPrimeraConfirmacion = codigoPrimeraConfirmacion;
        this.codigoSegundaConfirmacion = codigoSegundaConfirmacion;
        this.importeEnCentimos = importeEnCentimos;
        this.estado = ESTADO_PENDIENTE;
    }

    public int obtenerCodigoPrimeraConfirmacion() {
        return codigoPrimeraConfirmacion;
    }

    public int obtenerCodigoSegundaConfirmacion() {
        return codigoSegundaConfirmacion;
    }

    public int obtenerImporteEnCentimos() {
        return importeEnCentimos;
    }

    public String obtenerEstado() {
        return estado;
    }

    public boolean coincidenCodigos() {
        return codigoPrimeraConfirmacion == codigoSegundaConfirmacion;
    }

    public void procesarRespuestaTerminal(String respuestaTerminal) {
        if (!coincidenCodigos()) {
            this.estado = ESTADO_RECHAZADO;
            return;
        }
        if (ESTADO_APROBADO.equals(respuestaTerminal)) {
            this.estado = ESTADO_APROBADO;
        } else if (ESTADO_TIEMPO_AGOTADO.equals(respuestaTerminal)) {
            this.estado = ESTADO_TIEMPO_AGOTADO;
        } else {
            this.estado = ESTADO_RECHAZADO;
        }
    }
}
