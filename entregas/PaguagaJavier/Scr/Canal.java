public class Canal {
    private int codigo;
    private Producto productoReferencia;
    private Pila unidades;

    public Canal(int codigo, Producto productoReferencia) {
        this.codigo = codigo;
        this.productoReferencia = productoReferencia;
        this.unidades = new Pila();
    }

    public int obtenerCodigo() {
        return codigo;
    }

    public Producto obtenerProductoReferencia() {
        return productoReferencia;
    }

    public int obtenerCantidadUnidades() {
        return unidades.obtenerCantidad();
    }

    public boolean estaVacio() {
        return unidades.estaVacia();
    }

    public void reponerUnidades(int cantidadNueva) {
        if (cantidadNueva <= 0) {
            return;
        }
        Pila pilaAuxiliar = new Pila();
        while (!unidades.estaVacia()) {
            pilaAuxiliar.apilar(unidades.desapilar());
        }
        for (int contador = 0; contador < cantidadNueva; contador++) {
            Producto nuevaUnidad = new Producto(
                    productoReferencia.obtenerNombre(),
                    productoReferencia.obtenerPrecioEnCentimos()
            );
            unidades.apilar(nuevaUnidad);
        }
        while (!pilaAuxiliar.estaVacia()) {
            unidades.apilar(pilaAuxiliar.desapilar());
        }
    }

    public Producto dispensarUnidad() {
        return (Producto) unidades.desapilar();
    }
}