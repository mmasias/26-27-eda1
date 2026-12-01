
public class Canal {

    private int codigo;
    private String producto;
    private int precio;
    private Cola productos;

    public Canal(int codigo, String producto, int precio) {
        this.codigo = codigo;
        this.producto = producto;
        this.precio = precio;
        productos = new Cola();
    }

    public void reponer(int valor) {
        productos.encolar(valor);
    }

    public int dispensar() {
        assert !productos.estaVacia();
        return productos.desencolar();
    }

    public boolean estaAgotado() {
        return productos.estaVacia();
    }

    public int getCodigo(){
        return codigo;
    }
    public int getPrecio(){
        return precio;
    }
}
