package entregas.garrastazuAsier;

public class Canal {

    private String codigo;
    private Producto producto;
    private Cola unidades;

    public Canal(String codigo, Producto producto, int capacidad) {
        this.codigo = codigo;
        this.producto = producto;
        this.unidades = new Cola(capacidad);
    }

    public String getCodigo() {
        return codigo;
    }

    public Producto getProducto() {
        return producto;
    }

    public void reponer(Producto producto) {
        unidades.encolar(producto);
    }

    public Producto vender() {
        return (Producto) unidades.desencolar();
    }

    public boolean estaVacio() {
        return unidades.estaVacia();
    }

    public int getCantidad() {
        return unidades.getCantidad();
    }

    public String toString() {
        return codigo + " - "
                + producto.getNombre()
                + " - Stock: "
                + getCantidad();
    }
}