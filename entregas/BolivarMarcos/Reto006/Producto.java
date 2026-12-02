package entregas.BolivarMarcos.Reto006;

class Producto {

    private String nombre;
    private Producto siguiente;

    public Producto(String nombre) {
        this.nombre = nombre;
        this.siguiente = null;
    }

    public String getNombre() {
        return nombre;
    }

    public Producto getSiguiente() {
        return siguiente;
    }

    public void setSiguiente(Producto siguiente) {
        this.siguiente = siguiente;
    }
}
