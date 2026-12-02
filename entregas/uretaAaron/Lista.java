package entregas.uretaAaron;

public class Lista {
    private Nodo cabeza;
    private int tamano;

    public Lista() {
        this.cabeza = null;
        this.tamano = 0;
    }

    public void agregar(Object dato) {
        Nodo nuevo = new Nodo(dato);
        if (cabeza == null) {
            cabeza = nuevo;
        } else {
            Nodo actual = cabeza;
            while (actual.getSiguiente() != null) {
                actual = actual.getSiguiente();
            }
            actual.setSiguiente(nuevo);
        }
        tamano++;
    }

    public Object obtener(int indice) {
        assert indice >= 0 && indice < tamano : "Error: Indice fuera de rango al obtener";
        Nodo actual = cabeza;
        int contador = 0;
        while (contador < indice) {
            actual = actual.getSiguiente();
            contador++;
        }
        return actual.getDato();
    }

    public void eliminar(int indice) {
        assert indice >= 0 && indice < tamano : "Error: Indice fuera de rango al eliminar";
        if (indice == 0) {
            cabeza = cabeza.getSiguiente();
        } else {
            Nodo actual = cabeza;
            int contador = 0;
            while (contador < indice - 1) {
                actual = actual.getSiguiente();
                contador++;
            }
            actual.setSiguiente(actual.getSiguiente().getSiguiente());
        }
        tamano--;
    }

    public void vaciar() {
        cabeza = null;
        tamano = 0;
    }

    public boolean estaVacia() {
        return tamano == 0;
    }

    public int tamano() {
        return tamano;
    }
}