public class Canal {

    private int codigo;
    private String producto;
    private int precio;
    private Cola unidades;

    public Canal(int codigo, String producto, int precio) {
        this.codigo = codigo;
        this.producto = producto;
        this.precio = precio;
        unidades = new Cola();
    }

    public void reponer(int diaDeReposicion, int cantidad) {
        for (int i = 0; i < cantidad; i++) {
            unidades.encolar(diaDeReposicion);
        }
    }

    public int sacarUnidad() {
        return unidades.desencolar();
    }

    public boolean quedanUnidades() {
        return !unidades.estaVacia();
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
