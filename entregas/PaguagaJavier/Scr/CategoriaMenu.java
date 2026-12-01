public class CategoriaMenu {
    private String nombreCategoria;
    private Lista codigosCanales;

    public CategoriaMenu(String nombreCategoria) {
        this.nombreCategoria = nombreCategoria;
        this.codigosCanales = new Lista();
    }

    public String obtenerNombreCategoria() {
        return nombreCategoria;
    }

    public Lista obtenerCodigosCanales() {
        return codigosCanales;
    }

    public void agregarCodigoCanal(int codigoCanal) {
        codigosCanales.agregarAlFinal(Integer.valueOf(codigoCanal));
    }
}
