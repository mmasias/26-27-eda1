public class Canal {
    private int codigo;
    private String producto;
    private int precio;
    private Cola<Producto> unidades;

    public Canal(int codigo, String producto, int precio) {
        this.codigo = codigo;
        this.producto = producto;
        this.precio = precio;
        unidades = new Cola<>();
    }

    public void reponer(int cantidad, String dia) {
        for (int i = 0; i < cantidad; i++) {
            unidades.encolar(new Producto(producto, dia));
        }
    }

    public Producto dispensar() {
        assert !estaAgotado();
        return unidades.desencolar();
    }

    public boolean estaAgotado() {
        return unidades.estaVacia();
    }

    public int getCodigo() {
        return codigo;
    }

    public int getPrecio() {
        return precio;
    }
}
