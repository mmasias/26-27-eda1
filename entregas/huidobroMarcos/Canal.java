package entregas.huidobroMarcos;
public class Canal {

    private int codigo;
    private String producto;
    private int precio;
    private Cola<String> unidades;

    public Canal(int codigo, String producto, int precio) {
        this.codigo = codigo;
        this.producto = producto;
        this.precio = precio;
        unidades = new Cola<>();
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

    public boolean estaAgotado() {
        return unidades.estaVacia();
    }

    public void reponer(int cantidad) {
        for (int i = 0; i < cantidad; i++) {
            unidades.encolar(producto);
        }
    }

    public String vender() {
        return unidades.desencolar();
    }
}
