
public class Pila {

    private Nodo cima;
    private int tamaño;

    public Pila() {
        cima = null;
        tamaño = 0;
    }

    public boolean estaVacia() {
        return cima == null;
    }

    public void apilar(int dato) {
        Nodo nuevo = new Nodo(dato);

        nuevo.setSiguiente(cima);
        cima = nuevo;

        tamaño++;
    }

    public int desapilar() {
        if (estaVacia()) {
            return -1;
        }

        int dato = cima.getDato();
        cima = cima.getSiguiente();

        tamaño--;
        return dato;
    }

    public int cima() {
        if (estaVacia()) {
            return -1;
        }

        return cima.getDato();
    }

    public int getTamaño() {
        return tamaño;
    }

    public int contar(int valor) {
        int contador = 0;
        Nodo actual = cima;

        while (actual != null) {
            if (actual.getDato() == valor) {
                contador++;
            }

            actual = actual.getSiguiente();
        }

        return contador;
    }

    public void vaciar() {
        cima = null;
        tamaño = 0;
    }

    public void mostrar() {
        Nodo actual = cima;

        while (actual != null) {
            System.out.println(actual.getDato() + " céntimos");
            actual = actual.getSiguiente();
        }
    }
}
