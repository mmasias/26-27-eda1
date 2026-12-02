public class canal {
    private int codigo;
    private String nombre;
    private int precio;
    private cola unidades;
    private int cantidadUnidades;

    public canal(int codigo, String nombre, int precio) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.precio = precio;
        this.unidades = new cola();
        this.cantidadUnidades = 0;
    }

    public void reponer(int cantidad) {
        assert cantidad > 0;

        for (int i = 0; i < cantidad; i++) {
            unidades.encolar(1);
            cantidadUnidades++;
        }
    }

    public void dispensar() {
        assert !estaAgotado();

        unidades.desencolar();
        cantidadUnidades--;
    }

    public boolean estaAgotado() {
    return unidades.esta_vacia();
}

    public int getCodigo() {
        return codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public int getPrecio() {
        return precio;
    }

    public int getCantidadUnidades() {
        return cantidadUnidades;
    }
}