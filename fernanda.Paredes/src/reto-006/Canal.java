public final class Canal {
    private final String codigo;
    private final Producto producto;
    private final Cola<Producto> unidades = new Cola<>();

    public Canal(String codigo, Producto producto) {
        if (codigo == null || codigo.isEmpty() || producto == null) {
            throw new IllegalArgumentException("El canal necesita código y producto.");
        }
        this.codigo = codigo;
        this.producto = producto;
    }

    public void reponer(int cantidad) {
        if (cantidad < 0) {
            throw new IllegalArgumentException("La reposición no puede ser negativa.");
        }
        for (int i = 0; i < cantidad; i++) {
            reponer(producto);
        }
    }

    public void reponer(Producto unidad) {
        if (unidad == null || !unidad.nombre().equals(producto.nombre())
                || unidad.precioCentimos() != producto.precioCentimos()) {
            throw new IllegalArgumentException("El canal solo admite unidades de su producto.");
        }
        unidades.encolar(unidad);
    }

    public String codigo() {
        return codigo;
    }

    public Producto producto() {
        return producto;
    }

    public boolean estaAgotado() {
        return unidades.estaVacia();
    }

    public Producto vender() {
        return unidades.desencolar();
    }
}
