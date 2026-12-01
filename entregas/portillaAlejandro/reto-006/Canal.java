
public class Canal {

    private int codigo;
    private int precio;
    private String nombre;
    private Cola unidades;

    public Canal(int codigo, int precio, String nombre) {
        this.codigo = codigo;
        this.precio = precio;
        this.nombre = nombre;
        this.unidades = new Cola();
    }

    public int getCodigo() {
        return codigo;
    }

    public int getPrecio() {
        return precio;
    }

    public String getNombre() {
        return nombre;
    }

    public int getUnidades() {
        return unidades.getTamaño();
    }

    public void reponer(int cantidad) {
        for (int i = 0; i < cantidad; i++) {
            unidades.encolar(1);
        }
    }

    public boolean hayUnidades() {
        return !unidades.estaVacia();
    }

    public boolean vender() {
        if (unidades.estaVacia()) {
            return false;
        }

        unidades.desencolar();
        return true;
    }

    public void mostrarInformacion() {
        System.out.println("Código: " + codigo);
        System.out.println("Producto: " + nombre);
        System.out.println("Precio: " + precio + " céntimos");
        System.out.println("Unidades disponibles: " + getUnidades());
    }
}
