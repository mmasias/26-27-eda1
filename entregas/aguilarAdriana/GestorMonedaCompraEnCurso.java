package entregas.aguilarAdriana;

class GestorMonedaCompraEnCurso {

    private Pila<Integer> monedasCompraEnCurso;

    GestorMonedaCompraEnCurso() {
        monedasCompraEnCurso = new Pila<>();
    }

    void insertar(int valor) {
        assert valor > 0 : "Una moneda tiene que tener valor positivo";
        monedasCompraEnCurso.apilar(valor);
    }

    int sacarMoneda() {
        assert !estaVacia() : "No hay monedas de la compra en curso";
        return monedasCompraEnCurso.desapilar();
    }

    // Suma la pila sin perderla: pasa las monedas a una pila auxiliar
    // y luego las vuelve a apilar en el mismo orden.
    int calcularSaldo() {
        Pila<Integer> auxiliar = new Pila<>();
        int saldo = 0;
        while (!monedasCompraEnCurso.estaVacia()) {
            int moneda = monedasCompraEnCurso.desapilar();
            saldo += moneda;
            auxiliar.apilar(moneda);
        }
        while (!auxiliar.estaVacia()) {
            monedasCompraEnCurso.apilar(auxiliar.desapilar());
        }
        return saldo;
    }

    boolean estaVacia() {
        return monedasCompraEnCurso.estaVacia();
    }
}
