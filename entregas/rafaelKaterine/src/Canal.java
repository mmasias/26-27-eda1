public class Canal {
    private int codigo;
    private String nombre;
    private int precio;
    private Cola<Producto> productos;

    public Canal(int codigo, String nombre, int precio) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.precio = precio;
        this.productos = new Cola<>();
    }

    public void reponer(Producto producto) {
        productos.encolar(producto);
    }

    public Producto vender() {
        return productos.desencolar();
    }

    public boolean estaAgotado() {
        return productos.estaVacia();
    }

    public int getCodigo() {
        return codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public int getPrecio() {
        return precio;
    }
}