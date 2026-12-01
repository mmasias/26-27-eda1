public class ColaProductos {
    private NodoProductos primero;
    private NodoProductos ultimo;
    private int tamaño;
    private int capacidadMaxima;

    public ColaProductos() {
        this.primero = null;
        this.ultimo = null;
        this.tamaño = 0;
        this.capacidadMaxima = 10;
    }

    public boolean estaVacia() {
        return tamaño == 0;
    }

    public void encolar(String nombre) {
        if (tamaño < capacidadMaxima) {
            NodoProductos nuevoNodo = new NodoProductos(nombre);
            if (estaVacia()) {
                primero = nuevoNodo;
                ultimo = nuevoNodo;
            } else {
                ultimo.siguiente = nuevoNodo;
                ultimo = nuevoNodo;
            }
            tamaño++;
        } else {
            System.out.println("La cola está llena. No se puede agregar más productos.");
        }
    }

    public String desencolar() {
        if (estaVacia()) {
            return null;
        }
        String nombre = primero.nombre;
        primero = primero.siguiente;
        tamaño--;
        if (primero == null) {
            ultimo = null;
        }
        return nombre;
    }

    public int getTamaño() {
        return tamaño;
    }
}
