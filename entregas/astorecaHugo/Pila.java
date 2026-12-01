public class Pila {
    private Nodo primero;
    private Console console;
    private int cantidad;
    private int capacidadMaxima;

    public Pila(int capacidadMaxima) {
        primero = null;
        console = new Console();
        this.capacidadMaxima = capacidadMaxima;
        this.cantidad = 0;

    }

    public Pila() {
        primero = null;
        console = new Console();
        cantidad = 0;
        capacidadMaxima = 1000;
    }

    public void apilar(int valor) {
        assert !this.estaLlena();
        Nodo nuevo = new Nodo(valor, primero);
        primero = nuevo;
        cantidad++;
    }

    public int desapilar() {
        assert !this.estaVacia();
        int valor = primero.getValor();
        primero = primero.getSiguiente();
        cantidad--;
        return valor;

    }

    public boolean estaVacia() {
        return primero == null;
    }

    public void mostrar() {
        Nodo actual = primero;
        console.write("pila-> ");
        while (actual != null) {

            console.write("[" + actual.getValor() + "]");
            actual = actual.getSiguiente();
        }
        console.writeln();
    }

    public boolean estaLlena() {
        return cantidad == capacidadMaxima;
    }

    public int getCantidad() {
        return cantidad;
    }
    public int verTope() {
        assert !estaVacia();
        return primero.getValor();
}
}