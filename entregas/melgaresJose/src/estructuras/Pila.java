package estructuras;

public class Pila {
    private Nodo cima;

    public Pila() {
        cima = null;
    }

    public void apilar(String valor) {
        cima = new Nodo(valor, cima);
    }

    public String desapilar() {
        assert !estaVacia();
        String valor = cima.getValor();
        cima = cima.getSiguiente();
        return valor;
    }

    public boolean estaVacia() {
        return cima == null;
    }
}