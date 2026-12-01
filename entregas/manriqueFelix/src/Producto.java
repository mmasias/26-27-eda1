public class Producto {
    private String nombre;
    private String lote;

    public Producto(String nombre, String lote) {
        this.nombre = nombre;
        this.lote = lote;
    }

    public String getNombre() {
        return this.nombre;
    }

    public String getLote() {
        return this.lote;
    }

    public String toString() {
        return this.nombre + " (" + this.lote + ")";
    }
}