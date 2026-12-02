
public class Canal {
    private int codigo;
    private int precio;
    private String producto;
    private Cola unidades;

    public Canal(int codigo, String producto, int precio) {
        this.codigo = codigo;
        this.producto = producto;
        this.precio = precio;
        unidades = new Cola();
    }

    public void reponer(int cantidad) {
        for (int i = 0; i < cantidad; i++) {
            unidades.encolar(1);
        }
    }

    public boolean estaAgotado() {
        return unidades.estaVacia();
    }

    public boolean vender() {
        if (estaAgotado()) {
            return false;
        }

        unidades.desencolar();
        return true;
    }

    public int getCodigo() {
        return codigo;
    }

    public int getPrecio() {
        return precio;
    }

    public String getProducto() {
        return producto;
    }

    public int getUnidades() {
        return unidades.getCantidad();
    }
}
