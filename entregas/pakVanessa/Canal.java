public class Canal {

    private String codigo;
    private String nombreProducto;
    private int precio;
    private Cola<Producto> unidades;

    public Canal(String codigo, String nombreProducto,
                 int precio) {

        this.codigo = codigo;
        this.nombreProducto = nombreProducto;
        this.precio = precio;
        unidades = new Cola<Producto>();
    }

    public void reponer(int cantidad) {
        for (int i = 0; i < cantidad; i++) {
            unidades.encolar(new Producto(nombreProducto));
        }
    }

    public Producto dispensar() {
        return unidades.desencolar();
    }

    public boolean tieneProductos() {
        return !unidades.estaVacia();
    }

    public String getCodigo() {
        return codigo;
    }

    public String getNombreProducto() {
        return nombreProducto;
    }

    public int getPrecio() {
        return precio;
    }

    public int getExistencias() {
        return unidades.getCantidad();
    }
}