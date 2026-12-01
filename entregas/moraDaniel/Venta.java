public class Venta {

    private final int codigoCanal;
    private final String nombreProducto;
    private final int precioEnCentimos;
    private final String medioPago;

    public Venta(int codigoCanal, String nombreProducto, int precioEnCentimos, String medioPago) {
        this.codigoCanal = codigoCanal;
        this.nombreProducto = nombreProducto;
        this.precioEnCentimos = precioEnCentimos;
        this.medioPago = medioPago;
    }

    @Override
    public String toString() {
        return "[" + codigoCanal + "] " + nombreProducto + " - " + Formato.formatearEuros(precioEnCentimos) + " ("
                + medioPago + ")";
    }
}