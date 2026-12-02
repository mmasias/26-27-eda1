package entregas.BolivarMarcos.Reto006;

class Pila {

    private Nodo cima;
    private int tamano;

    public Pila() {
        this.cima = null;
        this.tamano = 0;
    }

    public boolean estaVacia() {
        return cima == null;
    }

    public int getTamano() {
        return tamano;
    }

    public void apilar(int moneda) {
        Nodo nuevo = new Nodo(moneda);
        nuevo.setSiguiente(cima);
        cima = nuevo;
        tamano++;
    }

    public int desapilar() {
        assert !estaVacia() : "La pila no puede estar vacia";
        int moneda = cima.getValor();
        cima = cima.getSiguiente();
        tamano--;
        return moneda;
    }

    public int verCima() {
        assert !estaVacia() : "La pila no puede estar vacia";
        return cima.getValor();
    }
}
