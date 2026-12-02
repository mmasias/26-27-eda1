public class Canal {
    private int codigo;
    private String producto;
    private int precio;
    private Cola<Integer> unidades;

    public Canal(int codigo, String producto, int precio) {
        this.codigo = codigo;
        this.producto = producto;
        this.precio = precio;
        unidades = new Cola<>();
    }

    public void reponer(int cantidad, int dia) {
        for (int i = 0; i < cantidad; i++) {
            unidades.encolar(dia);
        }
    }

    public int dispensar() {
        return unidades.desencolar();
    }

    public boolean estaAgotado() {
        return unidades.estaVacia();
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

    public int unidadesDisponibles() {
        return unidades.tamaño();
    }
}
