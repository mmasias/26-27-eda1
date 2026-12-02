package entregas;

public class Unidad {
    private final String producto;
    private final int diaReposicion;

    public Unidad(String producto, int diaReposicion) {
        this.producto = producto;
        this.diaReposicion = diaReposicion;
    }

    @Override
    public String toString() {
        return producto + " (repuesta el día " + diaReposicion + ")";
    }
}
