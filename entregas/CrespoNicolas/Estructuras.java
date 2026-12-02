class Nodo<T> {
    T dato;
    Nodo<T> siguiente;

    public Nodo(T dato) {
        this.dato = dato;
        this.siguiente = null;
    }
}

class Cola<T> {
    private Nodo<T> frente;
    private Nodo<T> fin;
    private int tamano;

    public Cola() {
        frente = null;
        fin = null;
        tamano = 0;
    }

    public boolean estaVacia() {
        return frente == null;
    }

    public int tamano() {
        return tamano;
    }

    public void encolar(T dato) {
        Nodo<T> nuevo = new Nodo<>(dato);
        if (estaVacia()) {
            frente = nuevo;
            fin = nuevo;
        } else {
            fin.siguiente = nuevo;
            fin = nuevo;
        }
        tamano++;
    }

    public T desencolar() {
        if (estaVacia()) return null;
        T dato = frente.dato;
        frente = frente.siguiente;
        if (frente == null) fin = null;
        tamano--;
        return dato;
    }
}

class Pila<T> {
    private Nodo<T> cima;
    private int tamano;
    private int capacidadMaxima;

    public Pila(int capacidadMaxima) {
        this.cima = null;
        this.tamano = 0;
        this.capacidadMaxima = capacidadMaxima;
    }

    public boolean estaVacia() {
        return cima == null;
    }

    public boolean estaLlena() {
        return capacidadMaxima > 0 && tamano >= capacidadMaxima;
    }

    public int tamano() {
        return tamano;
    }

    public boolean apilar(T dato) {
        if (estaLlena()) return false;
        Nodo<T> nuevo = new Nodo<>(dato);
        nuevo.siguiente = cima;
        cima = nuevo;
        tamano++;
        return true;
    }

    public T desapilar() {
        if (estaVacia()) return null;
        T dato = cima.dato;
        cima = cima.siguiente;
        tamano--;
        return dato;
    }
}

class Lista<T> {
    private Nodo<T> cabeza;
    private int tamano;

    public Lista() {
        cabeza = null;
        tamano = 0;
    }

    public void insertar(T dato) {
        Nodo<T> nuevo = new Nodo<>(dato);
        if (cabeza == null) {
            cabeza = nuevo;
        } else {
            Nodo<T> actual = cabeza;
            while (actual.siguiente != null) {
                actual = actual.siguiente;
            }
            actual.siguiente = nuevo;
        }
        tamano++;
    }

    public T obtener(int indice) {
        if (indice < 0 || indice >= tamano) return null;
        Nodo<T> actual = cabeza;
        for (int i = 0; i < indice; i++) {
            actual = actual.siguiente;
        }
        return actual.dato;
    }

    public int tamano() {
        return tamano;
    }
}
