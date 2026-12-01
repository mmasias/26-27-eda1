public class Venta {

    private int dia;
    private int codigo;
    private String producto;
    private int precio;

    public Venta(int dia, int codigo, String producto, int precio) {
        this.dia = dia;
        this.codigo = codigo;
        this.producto = producto;
        this.precio = precio;
    }

    public int getPrecio() {
        return precio;
    }

    public String toString() {
        return "Dia " + dia + " | canal " + codigo + " | " + producto + " | " + Maquina.euros(precio);
    }
}
