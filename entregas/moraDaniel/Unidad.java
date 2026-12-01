public class Unidad {

    private final String nombreProducto;
    private final String diaReposicion;

    public Unidad(String nombreProducto, String diaReposicion) {
        this.nombreProducto = nombreProducto;
        this.diaReposicion = diaReposicion;
    }

    @Override
    public String toString() {
        return nombreProducto + " (repuesta el " + diaReposicion + ")";
    }
}