public final class Canal {
    private final int codigo;
    private final Producto producto;
    private final int precioCentimos;
    private final Cola stock;

    public Canal(int codigo, Producto producto, int precioCentimos) {
        if (producto == null) {
            throw new IllegalArgumentException("El producto no puede ser nulo");
        }
        if (precioCentimos <= 0) {
            throw new IllegalArgumentException("El precio debe ser mayor que cero");
        }
        this.codigo = codigo;
        this.producto = producto;
        this.precioCentimos = precioCentimos;
        this.stock = new Cola();
    }

    public void reponer(int cantidad) {
        if (cantidad < 0) {
            throw new IllegalArgumentException("La cantidad no puede ser negativa");
        }
        for (int i = 0; i < cantidad; i++) {
            stock.encolar(producto);
        }
    }

    public int getCodigo() {
        return codigo;
    }

    public Producto getProducto() {
        return producto;
    }

    public int getPrecioCentimos() {
        return precioCentimos;
    }

    public int getUnidadesDisponibles() {
        return stock.tamano();
    }

    public boolean tieneStock() {
        return !stock.estaVacia();
    }

    public Producto desencolar() {
        return stock.desencolar();
    }
}
