public class Canal {
    private final int codigo;
    private final int precio;
    private final String nombre;
    private final Cola unidades = new Cola();
    private int siguienteUnidad = 1;

    public Canal(int codigo, int precio, String nombre) {
        this.codigo = codigo;
        this.precio = precio;
        this.nombre = nombre;
    }

    public void reponer(int cantidad) {
        for (int i = 0; i < cantidad; i++) {
            unidades.encolar(siguienteUnidad++);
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