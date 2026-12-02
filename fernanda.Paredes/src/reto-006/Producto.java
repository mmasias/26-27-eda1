public final class Producto {
    private final String nombre;
    private final int precioCentimos;

    public Producto(String nombre, int precioCentimos) {
        if (nombre == null || nombre.isEmpty() || precioCentimos <= 0 || precioCentimos % 5 != 0) {
            throw new IllegalArgumentException("El producto necesita nombre y precio positivo en múltiplos de 5 c.");
        }
        this.nombre = nombre;
        this.precioCentimos = precioCentimos;
    }

    public String nombre() {
        return nombre;
    }

    public int precioCentimos() {
        return precioCentimos;
    }
}
