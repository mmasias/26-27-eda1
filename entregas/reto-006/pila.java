public class pila {
    private nodo cima;

    public pila() {
        cima = null;
    }

    public void apilar(int valor) {
        cima = new nodo(valor, cima);
    }

    public int desapilar() {
        assert !esta_vacia();

        int valor = cima.getvalor();
        cima = cima.getsiguiente();

        return valor;
    }

    public boolean esta_vacia() {
        return cima == null;
    }
}