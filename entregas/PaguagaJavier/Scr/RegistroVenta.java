public class RegistroVenta {
    private int numeroOperacion;
    private int codigoCanal;
    private String nombreProducto;
    private int precioEnCentimos;
    private String metodoPago;
    private String estadoPago;

    public RegistroVenta(
            int numeroOperacion,
            int codigoCanal,
            String nombreProducto,
            int precioEnCentimos,
            String metodoPago,
            String estadoPago) {
        this.numeroOperacion = numeroOperacion;
        this.codigoCanal = codigoCanal;
        this.nombreProducto = nombreProducto;
        this.precioEnCentimos = precioEnCentimos;
        this.metodoPago = metodoPago;
        this.estadoPago = estadoPago;
    }

    public int obtenerNumeroOperacion() {
        return numeroOperacion;
    }

    public int obtenerCodigoCanal() {
        return codigoCanal;
    }

    public String obtenerNombreProducto() {
        return nombreProducto;
    }

    public int obtenerPrecioEnCentimos() {
        return precioEnCentimos;
    }

    public String obtenerMetodoPago() {
        return metodoPago;
    }

    public String obtenerEstadoPago() {
        return estadoPago;
    }

    public String formatearResumen() {
        return "Venta #" + numeroOperacion
                + " | Canal " + codigoCanal
                + " | " + nombreProducto
                + " | " + Moneda.formatearCentimos(precioEnCentimos)
                + " | " + metodoPago
                + " | Estado: " + estadoPago;
    }
}
