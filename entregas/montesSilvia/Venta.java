public class Venta {
    private final int codigo, precio;
    private final String producto, medio;
    public Venta(Canal c, String medio) { codigo=c.getCodigo(); precio=c.getPrecio(); producto=c.getNombre(); this.medio=medio; }
    public String toString() { return codigo + " - " + producto + " - " + precio + " c - " + medio; }
}