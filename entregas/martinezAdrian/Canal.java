public class Canal {

    private int codigo;
    private String producto;
    private int precio;
    private Cola unidades;

    public Canal(int codigo, String producto, int precio) {
        assert precio > 0 : "El precio del canal debe ser positivo";
        this.codigo = codigo;
        this.producto = producto;
        this.precio = precio;
        this.unidades = new Cola();
    }

    public void reponer(int diaReposicion, int cantidad) {
        assert cantidad > 0 : "La cantidad a reponer debe ser positiva";
        for (int i = 0; i < cantidad; i++) {
            unidades.encolar(diaReposicion);
        }
    }

    public int dispensar() {
        assert quedanUnidades() : "No quedan unidades en el canal";
        return unidades.desencolar();
    }

    public boolean quedanUnidades() {
        return !unidades.estaVacia();
    }

    public int getUnidadesDisponibles() {
        return unidades.getCantidad();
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
