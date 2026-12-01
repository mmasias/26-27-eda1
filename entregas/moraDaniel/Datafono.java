public class Datafono {

    public static final String ESPERANDO = "ESPERANDO RESPUESTA";
    public static final String APROBADO = "APROBADO";
    public static final String RECHAZADO = "RECHAZADO";
    public static final String TIEMPO_AGOTADO = "TIEMPO AGOTADO";

    private String estadoPago = ESPERANDO;

    public String cobrar(Tarjeta tarjeta, int importeEnCentimos) {
        estadoPago = ESPERANDO;
        if (!tarjeta.tieneRespuestaATiempo()) {
            estadoPago = TIEMPO_AGOTADO;
        } else if (tarjeta.puedeCubrir(importeEnCentimos)) {
            estadoPago = APROBADO;
        } else {
            estadoPago = RECHAZADO;
        }
        return estadoPago;
    }

}```
