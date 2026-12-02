package entregas;

public class Canal {
    private final int codigo;
    private final String producto;
    private final int precio;
    private final int capacidad;
    private Cola<Unidad> unidades;

    public Canal(int codigo, String producto, int precio, int capacidad) {
        this.codigo = codigo;
        this.producto = producto;
        this.precio = precio;
        this.capacidad = capacidad;
        this.unidades = new Cola<>();
    }

    public int reponer(int cantidad, int dia) {
        int repuestas = 0;
        while (repuestas < cantidad && unidades.tamano() < capacidad) {
            unidades.encolar(new Unidad(producto, dia));
            repuestas++;
        }
        return repuestas;
    }

    public Unidad dispensar() {
        assert !estaAgotado();
        return unidades.desencolar();
    }

    public boolean estaAgotado() {
        return unidades.estaVacia();
    }

    public int existencias() {
        return unidades.tamano();
    }

    public int getCodigo() {
        return codigo;
    }

    public String getProducto() {
        return producto;
    }

    public int getPrecio() {
        return precio;
    }

    @Override
    public String toString() {
        return "[" + codigo + "] " + producto + " " + Euros.formatear(precio) + " x" + existencias();
    }
}