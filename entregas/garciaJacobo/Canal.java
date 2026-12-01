
public class Canal {
    private int codigo;
    private int precio;
    private String nombre;
    private Cola unidades;

    public Canal(int codigo, int precio, String nombre) {
        this.codigo = codigo;
        this.precio = precio;
        this.nombre = nombre;
        this.unidades = new Cola();
    }

    public void reponer(int valor) {
        unidades.encolar(valor);
    }

    public int dispensar() {
        assert !unidades.estaVacia();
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

    public String getNombre() {
        return nombre;
    }

    public int getCantidadUnidades() {
        return unidades.getCantidad();
    }
}