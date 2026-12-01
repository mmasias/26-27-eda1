package entregas.aguilarAdriana;

class Canal {

    private int codigo;
    private int precio;
    private Cola<Integer> unidades;
    private int unidadesRepuestas;

    Canal(int codigo, int precio) {
        assert precio > 0 : "El precio tiene que ser positivo";
        this.codigo = codigo;
        this.precio = precio;
        this.unidades = new Cola<>();
        this.unidadesRepuestas = 0;
    }

    boolean estaDisponible() {
        return !unidades.estaVacia();
    }


    int vender() {
        assert estaDisponible() : "No se puede vender de un canal agotado";
        return unidades.desencolar();
    }

    void reponer() {
        unidadesRepuestas++;
        unidades.encolar(unidadesRepuestas);
    }

    int getCodigo() {
        return codigo;
    }

    int getPrecio() {
        return precio;
    }

    int unidadesDisponibles() {
        return unidades.tamano();
    }
}
