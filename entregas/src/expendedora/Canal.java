package expendedora;

import expendedora.estructuras.Cola;

public class Canal {
    private final int codigo;
    private final int precioCentimos;
    private final Cola<Producto> productos;

    public Canal(int codigo, int precioCentimos) {
        if (precioCentimos <= 0) {
            throw new IllegalArgumentException("El precio debe ser mayor que cero.");
        }
        this.codigo = codigo;
        this.precioCentimos = precioCentimos;
        this.productos = new Cola<>();
    }

    public void reponer(Producto producto) {
        productos.encolar(producto);
    }

    public Producto dispensar() {
        if (productos.estaVacia()) {
            return null;
        }
        return productos.desencolar();
    }

    public boolean tieneProductos() {
        return !productos.estaVacia();
    }

    public int getCodigo() {
        return codigo;
    }

    public int getPrecioCentimos() {
        return precioCentimos;
    }

    public int getUnidades() {
        return productos.tamanio();
    }
}
