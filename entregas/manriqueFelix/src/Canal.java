public class Canal {
    private int codigo;
    private int precio;
    private ColaProductos unidades;

    public Canal(int codigo, int precio) {
        this.codigo = codigo;
        this.precio = precio;
        this.unidades = new ColaProductos();
    }

    public void reponer(Producto producto) {
        this.unidades.encolar(producto);
    }

    public Producto dispensar() {
        return this.unidades.desencolar();
    }

    public boolean tieneUnidades() {
        return !this.unidades.estaVacia();
    }

    public int getCodigo() {
        return this.codigo;
    }

    public int getPrecio() {
        return this.precio;
    }

    public int getStock() {
        return this.unidades.getCantidad();
    }
}