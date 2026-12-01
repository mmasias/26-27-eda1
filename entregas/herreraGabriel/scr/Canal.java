public class Canal {

    private int codigo;
    private String producto;
    private int precio;
    private int capacidad;
    private ColaProductos unidades;

    public Canal(int codigo, String producto, int precio, int capacidad) {
        this.codigo = codigo;
        this.producto = producto;
        this.precio = precio;
        this.capacidad = capacidad;
        this.unidades = new ColaProductos();
    }

    public int reponer(int cantidad, int diaCaducidad) {
        int repuestas = 0;
        while (repuestas < cantidad && unidades.cantidad() < capacidad) {
            unidades.encolar(new Producto(producto, diaCaducidad));
            repuestas++;
        }
        return repuestas;
    }

    public Producto dispensar() {
        return unidades.desencolar();
    }

    public Producto delante() {
        return unidades.primero();
    }

    public boolean estaVacio() {
        return unidades.estaVacia();
    }

    public int cantidad() {
        return unidades.cantidad();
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

    public int getCapacidad() {
        return capacidad;
    }
}
