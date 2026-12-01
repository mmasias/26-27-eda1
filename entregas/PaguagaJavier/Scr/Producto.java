public class Producto {
    private String nombre;
    private int precioEnCentimos;

    public Producto(String nombre, int precioEnCentimos) {
        this.nombre = nombre;
        this.precioEnCentimos = precioEnCentimos;
    }

    public String obtenerNombre() {
        return nombre;
    }

    public int obtenerPrecioEnCentimos() {
        return precioEnCentimos;
    }
}