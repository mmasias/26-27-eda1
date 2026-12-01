public class HuecoProducto {
    private final int codigo;
    private String producto;
    private int precio;
    private ColaProductos colaProductos;

    public HuecoProducto(int codigo, String producto, int precio) {
        this.codigo = codigo;
        this.producto = producto;
        this.precio = precio;
        this.colaProductos = new ColaProductos();
    }

    public void reponer(String nombreProducto) {
        colaProductos.encolar(nombreProducto);
    }

    public String vender() {
        return colaProductos.desencolar();
    }

    public boolean tieneStock() {
        return !colaProductos.estaVacia();
    }

    public int getStock() {
        return colaProductos.getTamaño();
    }

    public int getCodigo() {
        return codigo;
    }

    public String getProducto() {
        return producto;
    }

    public int getPrecio() {
        return precio;
    }

}
