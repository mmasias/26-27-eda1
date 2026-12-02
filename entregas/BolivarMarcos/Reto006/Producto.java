package entregas.BolivarMarcos.Reto006;

class Producto {

    private String nombre;
    private int diaReposicion;
    private Producto siguiente;

    public Producto(String nombre, int diaReposicion) {
        this.nombre = nombre;
        this.diaReposicion = diaReposicion;
        this.siguiente = null;
    }

    public String getNombre() {
        return nombre;
    }

    public int getDiaReposicion() {
        return diaReposicion;
    }

    public Producto getSiguiente() {
        return siguiente;
    }

    public void setSiguiente(Producto siguiente) {
        this.siguiente = siguiente;
    }
}
