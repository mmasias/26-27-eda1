public class Producto {
    private String nombre;
    private String diaReposicion;

    public Producto(String nombre, String diaReposicion) {
        this.nombre = nombre;
        this.diaReposicion = diaReposicion;
    }

    @Override
    public String toString() {
        return nombre + " del " + diaReposicion;
    }
}
