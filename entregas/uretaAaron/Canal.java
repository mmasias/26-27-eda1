package entregas.uretaAaron;

public class Canal {
    private int codigo;
    private String nombreProducto;
    private int precio;
    private Cola unidades;

    public Canal(int codigo, String nombreProducto, int precio) {
        assert precio > 0 : "Error: El precio debe ser positivo";
        this.codigo = codigo;
        this.nombreProducto = nombreProducto;
        this.precio = precio;
        this.unidades = new Cola();
    }

    public void reponer(int cantidad) {
        int i = 0;
        while (i < cantidad) {
            unidades.encolar(new Producto(nombreProducto));
            i++;
        }
    }

    public Producto dispensar() {
        assert !estaAgotado() : "Error: Canal agotado";
        return (Producto) unidades.desencolar();
    }

    public boolean estaAgotado() {
        return unidades.estaVacia();
    }

    public int getExistencias() {
        return unidades.getCantidad();
    }

    public int getCodigo() {
        return codigo;
    }

    public String getNombreProducto() {
        return nombreProducto;
    }

    public int getPrecio() {
        return precio;
    }
}