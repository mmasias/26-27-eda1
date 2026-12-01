
class Canal {

    private final int codigo;
    private final String producto;
    private final int precio;
    private final Chocobom unidades = new Chocobom();

    Canal(int codigo, String producto, int precio) {
        this.codigo = codigo;
        this.producto = producto;
        this.precio = precio;
    }

    void reponer(String etiqueta) {
        unidades.encolar(etiqueta);
    }

    String dispensar() {
        return (String) unidades.desencolar();
    }

    int codigo() {
        return codigo;
    }

    String producto() {
        return producto;
    }

    int precio() {
        return precio;
    }

    int cantidad() {
        return unidades.tamano();
    }
}
