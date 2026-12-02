package estructuras;

public class Lista {
    private Nodo primero;
    private int tamano;

    public Lista() {
        primero = null;
        tamano = 0;
    }

    public boolean estaVacia() {
        return primero == null;
    }

    public int contarElementos() {
        return tamano;
    }

    public void agregarAlFinal(String valor) {
        Nodo nuevo = new Nodo(valor, null);
        if (primero == null) {
            primero = nuevo;
        } else {
            Nodo actual = primero;
            while (actual.getSiguiente() != null) {
                actual = actual.getSiguiente();
            }
            actual.setSiguiente(nuevo);
        }
        tamano++;
    }

    public String elementoEn(int indice) {
        if (indice < 0 || indice >= tamano) {
            return "";
        }
        Nodo actual = primero;
        for (int i = 0; i < indice; i++) {
            actual = actual.getSiguiente();
        }
        return actual.getValor();
    }

    public boolean actualizarEn(int indice, String nuevoValor) {
        if (indice < 0 || indice >= tamano) {
            return false;
        }
        Nodo anterior = null;
        Nodo actual = primero;
        for (int i = 0; i < indice; i++) {
            anterior = actual;
            actual = actual.getSiguiente();
        }
        Nodo reemplazo = new Nodo(nuevoValor, actual.getSiguiente());
        if (anterior == null) {
            primero = reemplazo;
        } else {
            anterior.setSiguiente(reemplazo);
        }
        return true;
    }

    public boolean eliminarEn(int indice) {
        if (indice < 0 || indice >= tamano) {
            return false;
        }
        if (indice == 0) {
            primero = primero.getSiguiente();
        } else {
            Nodo anterior = primero;
            for (int i = 0; i < indice - 1; i++) {
                anterior = anterior.getSiguiente();
            }
            anterior.setSiguiente(anterior.getSiguiente().getSiguiente());
        }
        tamano--;
        return true;
    }

    public int buscarIndicePorPrefijo(String prefijo) {
        Nodo actual = primero;
        int indice = 0;
        while (actual != null) {
            if (actual.getValor().startsWith(prefijo)) {
                return indice;
            }
            actual = actual.getSiguiente();
            indice++;
        }
        return -1;
    }
}
