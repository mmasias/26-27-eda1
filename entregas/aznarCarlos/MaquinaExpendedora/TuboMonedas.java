
class TuboMonedas {

    private final int valor;
    private final int capacidad;
    private final Pila monedas = new Pila();

    TuboMonedas(int valor, int capacidad, int iniciales) {
        this.valor = valor;
        this.capacidad = capacidad;
        for (int i = 0; i < iniciales && i < capacidad; i++) {
            monedas.apilar(new Moneda(valor));
        }
    }

    boolean apilar(Moneda m) {
        if (m.valor() != valor || monedas.tamano() >= capacidad) {
            return false;
        }
        monedas.apilar(m);
        return true;
    }

    Moneda desapilar() {
        return (Moneda) monedas.desapilar();
    }

    int cantidad() {
        return monedas.tamano();
    }

    int valor() {
        return valor;
    
}
}