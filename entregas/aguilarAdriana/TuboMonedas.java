package entregas.aguilarAdriana;

class TuboMonedas {

    private int valor;
    private int capacidad;
    private int cantidad;
    private Cola<Integer> monedas;

    TuboMonedas(int valor, int capacidad) {
        assert valor > 0 : "El valor de la moneda tiene que ser positivo";
        assert capacidad > 0 : "La capacidad tiene que ser positiva";
        this.valor = valor;
        this.capacidad = capacidad;
        this.cantidad = 0;
        this.monedas = new Cola<>();
    }

    boolean estaLleno() {
        return cantidad == capacidad;
    }

    boolean estaVacio() {
        return cantidad == 0;
    }

    void meter() {
        assert !estaLleno() : "El tubo de " + valor + " c está lleno";
        monedas.encolar(valor);
        cantidad++;
        assert cantidad == monedas.tamano() : "Invariante roto en el tubo de " + valor + " c";
    }

    int sacar() {
        assert !estaVacio() : "El tubo de " + valor + " c está vacío";
        cantidad--;
        int moneda = monedas.desencolar();
        assert cantidad == monedas.tamano() : "Invariante roto en el tubo de " + valor + " c";
        return moneda;
    }

    int getValor() {
        return valor;
    }

    int getCantidad() {
        return cantidad;
    }
}
