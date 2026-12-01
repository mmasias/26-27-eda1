public class Canal {

    private final int codigo;
    private final String nombreProducto;
    private final int precioEnCentimos;
    private final Cola<Unidad> unidades = new Cola<>();

    public Canal(int codigo, String nombreProducto, int precioEnCentimos) {
        this.codigo = codigo;
        this.nombreProducto = nombreProducto;
        this.precioEnCentimos = precioEnCentimos;
    }

    // Reponer = encolar por detrás: lo repuesto hoy queda detrás de lo de ayer.
    public void reponer(int cantidadUnidades, String diaReposicion) {
        for (int unidadRepuesta = 0; unidadRepuesta < cantidadUnidades; unidadRepuesta++) {
            unidades.encolar(new Unidad(nombreProducto, diaReposicion));
        }
    }

    public Unidad dispensarUnidad() {
        return unidades.desencolar();
    }

    public boolean estaAgotado() {
        return unidades.estaVacia();
    }

    public boolean tieneCodigo(int codigoBuscado) {
        return codigo == codigoBuscado;
    }

    public int getCodigo() {
        return codigo;
    }

    public String getNombreProducto() {
        return nombreProducto;
    }

    public int getPrecioEnCentimos() {
        return precioEnCentimos;
    }
}