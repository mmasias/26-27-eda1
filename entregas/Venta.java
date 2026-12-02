package entregas;

public class Venta {
    private final int numero;
    private final int codigo;
    private final Unidad unidad;
    private final int precio;
    private final String medioDePago;

    public Venta(int numero, int codigo, Unidad unidad, int precio, String medioDePago) {
        this.numero = numero;
        this.codigo = codigo;
        this.unidad = unidad;
        this.precio = precio;
        this.medioDePago = medioDePago;
    }

    public int getPrecio() {
        return precio;
    }

    public String getMedioDePago() {
        return medioDePago;
    }

    @Override
    public String toString() {
        return "#" + numero + " [" + codigo + "] " + unidad + " " + Euros.formatear(precio) + " (" + medioDePago + ")";
    }
}