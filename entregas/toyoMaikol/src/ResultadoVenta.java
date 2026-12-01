public final class ResultadoVenta {
    private final EstadoVenta estado;
    private final Producto producto;
    private final int cambioCentimos;
    private final Pila monedasCambio;

    ResultadoVenta(EstadoVenta estado, Producto producto, int cambioCentimos,
                   Pila monedasCambio) {
        this.estado = estado;
        this.producto = producto;
        this.cambioCentimos = cambioCentimos;
        this.monedasCambio = monedasCambio.copia();
    }

    public EstadoVenta getEstado() {
        return estado;
    }

    public boolean fueExitosa() {
        return estado == EstadoVenta.EXITOSA;
    }

    public Producto getProducto() {
        return producto;
    }

    public int getCambioCentimos() {
        return cambioCentimos;
    }

    public Pila getMonedasCambio() {
        return monedasCambio.copia();
    }
}
