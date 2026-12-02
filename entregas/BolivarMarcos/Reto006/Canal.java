package entregas.BolivarMarcos.Reto006;

class Canal {

    private int codigo;
    private String nombreProducto;
    private int precio;
    private Cola unidades;
    private Canal siguiente;

    public Canal(int codigo, String nombreProducto, int precio) {
        this.codigo = codigo;
        this.nombreProducto = nombreProducto;
        this.precio = precio;
        this.unidades = new Cola();
        this.siguiente = null;
    }

    public void reponer(int cantidad, int dia) {
        for (int i = 0; i < cantidad; i++) {
            unidades.encolar(new Producto(nombreProducto, dia));
        }
    }

    public Producto dispensar() {
        return unidades.desencolar();
    }

    public boolean estaAgotado() {
        return unidades.estaVacia();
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

    public Canal getSiguiente() {
        return siguiente;
    }

    public void setSiguiente(Canal siguiente) {
        this.siguiente = siguiente;
    }
}
