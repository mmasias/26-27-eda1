public class Canal {
    private final int codigo, precio;
    private final String nombre;
    private final Cola<Producto> unidades = new Cola<>();
    public Canal(int codigo, String nombre, int precio) {
        if (precio <= 0 || precio % 5 != 0) throw new IllegalArgumentException("Precio inválido");
        this.codigo=codigo; this.nombre=nombre; this.precio=precio;
    }
    public void reponer(String lote) { unidades.encolar(new Producto(nombre,lote)); }
    public Producto dispensar() { return unidades.desencolar(); }
    public int getCodigo() { return codigo; }
    public int getPrecio() { return precio; }
    public String getNombre() { return nombre; }
    public int stock() { return unidades.tamano(); }
}
