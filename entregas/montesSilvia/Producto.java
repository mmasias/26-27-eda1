public class Producto {
    private final String nombre;
    private final String lote;
    public Producto(String nombre, String lote) { this.nombre = nombre; this.lote = lote; }
    public String getNombre() { return nombre; }
    public String getLote() { return lote; }
    public String toString() { return nombre + " (lote " + lote + ")"; }
}