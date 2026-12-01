public class Canal {

    private String codigo;
    private ColaProductos productos;

    public Canal(String codigo) {
        this.codigo = codigo;
        this.productos = new ColaProductos();
    }

    public String getCodigo() {
        return codigo;
    }

    public void reponer(Producto producto) {
        productos.encolar(producto);
    }

    public Producto dispensar() {
        assert !estaAgotado() :
            "No se puede dispensar de un canal vacio";

        return productos.desencolar();
    }

    public boolean estaAgotado() {
        return productos.estaVacia();
    }

    public int getCantidad() {
        return productos.getCantidad();
    }
}

